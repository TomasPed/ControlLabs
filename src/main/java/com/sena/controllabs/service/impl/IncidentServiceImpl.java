package com.sena.controllabs.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.controllabs.dto.IncidentPatchRequest;
import com.sena.controllabs.dto.IncidentRequest;
import com.sena.controllabs.dto.IncidentResponse;
import com.sena.controllabs.entity.IncidentEntity;
import com.sena.controllabs.entity.IncidentEntity.IncidentStatus;
import com.sena.controllabs.entity.UserEntity;
import com.sena.controllabs.exception.BusinessRuleException;
import com.sena.controllabs.exception.ConflictException;
import com.sena.controllabs.exception.ResourceNotFoundException;
import com.sena.controllabs.repository.EquipmentRepository;
import com.sena.controllabs.repository.IncidentRepository;
import com.sena.controllabs.repository.RoomRepository;
import com.sena.controllabs.repository.UserRepository;
import com.sena.controllabs.service.IncidentService;

@Service
@Transactional(readOnly = true)
public class IncidentServiceImpl implements IncidentService {

    private final IncidentRepository incidentRepository;
    private final EquipmentRepository equipmentRepository;
    private final RoomRepository roomRepository;
    private final UserRepository userRepository;

    public IncidentServiceImpl(IncidentRepository incidentRepository,
                               EquipmentRepository equipmentRepository,
                               RoomRepository roomRepository,
                               UserRepository userRepository) {
        this.incidentRepository = incidentRepository;
        this.equipmentRepository = equipmentRepository;
        this.roomRepository = roomRepository;
        this.userRepository = userRepository;
    }

    @Override
    public List<IncidentResponse> findAll(IncidentStatus status) {
        List<IncidentEntity> incidents = status == null
                ? incidentRepository.findAllByOrderByCreatedAtDesc()
                : incidentRepository.findByEstadoOrderByCreatedAtDesc(status);
        return incidents.stream().map(IncidentResponse::fromEntity).toList();
    }

    @Override
    public IncidentResponse findById(Long id) {
        return IncidentResponse.fromEntity(getIncident(id));
    }

    @Override
    @Transactional
    public IncidentResponse create(IncidentRequest request) {
        if (request.equipmentId() == null && request.roomId() == null) {
            throw new BusinessRuleException("La novedad debe asociarse a un equipo (equipmentId) o a un ambiente (roomId)");
        }

        UserEntity reporter = userRepository.findById(request.reportedBy())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado: " + request.reportedBy()));
        if (!Boolean.TRUE.equals(reporter.getActivo())) {
            throw new BusinessRuleException("El usuario " + reporter.getEmail() + " está inactivo");
        }

        IncidentEntity incident = new IncidentEntity();
        incident.setReportedBy(reporter);
        incident.setDescripcion(request.descripcion().trim());
        incident.setPrioridad(request.prioridad());
        incident.setEstado(IncidentStatus.PENDING);

        if (request.equipmentId() != null) {
            incident.setEquipment(equipmentRepository.findById(request.equipmentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Equipo no encontrado: " + request.equipmentId())));
        }
        if (request.roomId() != null) {
            incident.setRoom(roomRepository.findById(request.roomId())
                    .orElseThrow(() -> new ResourceNotFoundException("Ambiente no encontrado: " + request.roomId())));
        }
        return IncidentResponse.fromEntity(incidentRepository.save(incident));
    }

    @Override
    @Transactional
    public IncidentResponse patch(Long id, IncidentPatchRequest changes) {
        IncidentEntity incident = getIncident(id);

        if (changes.estado() != null && changes.estado() != incident.getEstado()) {
            // Solo se avanza en el ciclo PENDING -> IN_PROCESS -> RESOLVED; nunca se retrocede.
            if (changes.estado().ordinal() < incident.getEstado().ordinal()) {
                throw new ConflictException("No se puede pasar una novedad de " + incident.getEstado()
                        + " a " + changes.estado());
            }
            incident.setEstado(changes.estado());
        }
        if (changes.prioridad() != null) {
            incident.setPrioridad(changes.prioridad());
        }
        return IncidentResponse.fromEntity(incidentRepository.save(incident));
    }

    private IncidentEntity getIncident(Long id) {
        return incidentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Novedad no encontrada: " + id));
    }
}