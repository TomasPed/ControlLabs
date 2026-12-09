package com.sena.controllabs.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.controllabs.dto.EquipmentPatchRequest;
import com.sena.controllabs.dto.EquipmentRequest;
import com.sena.controllabs.dto.EquipmentResponse;
import com.sena.controllabs.entity.EquipmentEntity;
import com.sena.controllabs.entity.RoomEntity;
import com.sena.controllabs.exception.ConflictException;
import com.sena.controllabs.exception.ResourceNotFoundException;
import com.sena.controllabs.repository.EquipmentRepository;
import com.sena.controllabs.repository.RoomRepository;
import com.sena.controllabs.service.EquipmentService;

@Service
@Transactional(readOnly = true)
public class EquipmentServiceImpl implements EquipmentService {

    private final EquipmentRepository equipmentRepository;
    private final RoomRepository roomRepository;

    public EquipmentServiceImpl(EquipmentRepository equipmentRepository, RoomRepository roomRepository) {
        this.equipmentRepository = equipmentRepository;
        this.roomRepository = roomRepository;
    }

    @Override
    public List<EquipmentResponse> findAll(UUID roomId) {
        List<EquipmentEntity> equipment = roomId == null
                ? equipmentRepository.findAll()
                : equipmentRepository.findByRoomId(roomId);
        return equipment.stream().map(EquipmentResponse::fromEntity).toList();
    }

    @Override
    @Transactional
    public EquipmentResponse create(EquipmentRequest request) {
        RoomEntity room = getRoom(request.roomId());

        String placa = request.placaSena().trim();
        String codigo = request.codigoActivo().trim();
        if (equipmentRepository.existsByPlacaSena(placa)) {
            throw new ConflictException("Ya existe un equipo con la placa SENA " + placa);
        }
        if (equipmentRepository.existsByCodigoActivo(codigo)) {
            throw new ConflictException("Ya existe un equipo con el código de activo " + codigo);
        }

        EquipmentEntity equipment = new EquipmentEntity();
        equipment.setPlacaSena(placa);
        equipment.setCodigoActivo(codigo);
        equipment.setTipo(request.tipo());
        equipment.setRoom(room);
        equipment.setEstado(EquipmentEntity.EquipmentStatus.OPERATIVO);
        return EquipmentResponse.fromEntity(equipmentRepository.save(equipment));
    }

    @Override
    @Transactional
    public EquipmentResponse patch(UUID id, EquipmentPatchRequest changes) {
        EquipmentEntity equipment = equipmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipo no encontrado: " + id));

        if (changes.estado() != null) {
            equipment.setEstado(changes.estado());
        }
        if (changes.roomId() != null) {
            equipment.setRoom(getRoom(changes.roomId()));
        }
        return EquipmentResponse.fromEntity(equipmentRepository.save(equipment));
    }

    private RoomEntity getRoom(UUID roomId) {
        return roomRepository.findById(roomId)
                .orElseThrow(() -> new ResourceNotFoundException("Ambiente no encontrado: " + roomId));
    }
}