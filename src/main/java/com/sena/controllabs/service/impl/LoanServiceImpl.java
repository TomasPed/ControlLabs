package com.sena.controllabs.service.impl;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.List;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.controllabs.dto.LoanAcceptRequest;
import com.sena.controllabs.dto.LoanCreateRequest;
import com.sena.controllabs.dto.LoanResponse;
import com.sena.controllabs.entity.LoanEntity;
import com.sena.controllabs.entity.LoanEntity.LoanStatus;
import com.sena.controllabs.entity.RoomEntity;
import com.sena.controllabs.event.LoanAcceptedEvent;
import com.sena.controllabs.exception.BusinessRuleException;
import com.sena.controllabs.exception.ConflictException;
import com.sena.controllabs.exception.ResourceNotFoundException;
import com.sena.controllabs.repository.LoanRepository;
import com.sena.controllabs.repository.RoomRepository;
import com.sena.controllabs.service.LoanService;

@Service
@Transactional(readOnly = true)
public class LoanServiceImpl implements LoanService {

    /** Zona horaria en la que se interpretan las fechas sin offset enviadas por el cliente. */
    private static final ZoneId ZONE = ZoneId.of("America/Bogota");

    private final LoanRepository loanRepository;
    private final RoomRepository roomRepository;
    private final ApplicationEventPublisher eventPublisher;

    public LoanServiceImpl(LoanRepository loanRepository,
                           RoomRepository roomRepository,
                           ApplicationEventPublisher eventPublisher) {
        this.loanRepository = loanRepository;
        this.roomRepository = roomRepository;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public List<LoanResponse> findAll(String room, LocalDate startDate) {
        boolean hasRoom = room != null && !room.isBlank();
        OffsetDateTime from = startDate == null ? null : startDate.atStartOfDay(ZONE).toOffsetDateTime();

        List<LoanEntity> loans;
        if (hasRoom && from != null) {
            loans = loanRepository.findByRoomNombreIgnoreCaseAndFechaReciboGreaterThanEqualOrderByCreatedAtDesc(
                    room.trim(), from);
        } else if (hasRoom) {
            loans = loanRepository.findByRoomNombreIgnoreCaseOrderByCreatedAtDesc(room.trim());
        } else if (from != null) {
            loans = loanRepository.findByFechaReciboGreaterThanEqualOrderByCreatedAtDesc(from);
        } else {
            loans = loanRepository.findAllByOrderByCreatedAtDesc();
        }
        return loans.stream().map(LoanResponse::fromEntity).toList();
    }

    @Override
    public LoanResponse findById(Long id) {
        return LoanResponse.fromEntity(getLoan(id));
    }

    @Override
    @Transactional
    public LoanResponse create(LoanCreateRequest request) {
        RoomEntity room = roomRepository.findByNombreIgnoreCase(request.room().trim())
                .orElseThrow(() -> new ResourceNotFoundException("Aula no encontrada: " + request.room()));

        if (room.getEstado() != RoomEntity.RoomStatus.OPERATIVO) {
            throw new BusinessRuleException("El aula '" + room.getNombre() + "' no está operativa (estado "
                    + room.getEstado() + ")");
        }
        if (request.totalPcs() > room.getCapacidadPcs()) {
            throw new BusinessRuleException("El aula '" + room.getNombre() + "' solo tiene "
                    + room.getCapacidadPcs() + " PCs; no se pueden entregar " + request.totalPcs());
        }

        LoanEntity loan = new LoanEntity();
        loan.setRoom(room);
        loan.setTotalPcs(request.totalPcs());
        loan.setMouses(request.mouses());
        loan.setTeclados(request.keyboards());
        loan.setCargadores(request.chargers());
        loan.setFechaRecibo(request.receivedAt().atZone(ZONE).toOffsetDateTime());
        loan.setTvs(request.tvs());
        loan.setControlTv(request.tvRemote());
        loan.setInstructorNombre(request.instructorName().trim());
        loan.setInstructorTelefono(request.instructorPhone().trim());
        loan.setGuardaNombre(request.guardaName().trim());
        loan.setEstado(LoanStatus.PENDIENTE_APROBACION);
        return LoanResponse.fromEntity(loanRepository.save(loan));
    }

    @Override
    @Transactional
    public LoanResponse accept(Long id, LoanAcceptRequest request) {
        LoanEntity loan = getLoan(id);

        if (loan.getEstado() != LoanStatus.PENDIENTE_APROBACION) {
            throw new ConflictException("El acta " + id + " ya fue aprobada y firmada");
        }
        if (!loan.getInstructorNombre().equalsIgnoreCase(request.instructorName().trim())) {
            throw new BusinessRuleException("Solo el instructor registrado en el acta ("
                    + loan.getInstructorNombre() + ") puede firmarla");
        }

        loan.setEstado(LoanStatus.APROBADO_Y_FIRMADO);
        loan.setAcceptedAt(OffsetDateTime.now());
        loan.setObservaciones(request.observations());
        LoanEntity saved = loanRepository.save(loan);

        // Observer: avisa a quien esté suscrito (auditoría, notificaciones...) sin acoplarse a ellos.
        eventPublisher.publishEvent(new LoanAcceptedEvent(
                saved.getId(),
                saved.getRoom().getNombre(),
                saved.getInstructorNombre(),
                request.observations()));

        return LoanResponse.fromEntity(saved);
    }

    private LoanEntity getLoan(Long id) {
        return loanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Acta de entrega no encontrada: " + id));
    }
}
