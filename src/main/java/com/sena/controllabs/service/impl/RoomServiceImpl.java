package com.sena.controllabs.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.controllabs.dto.RoomPatchRequest;
import com.sena.controllabs.entity.RoomEntity;
import com.sena.controllabs.exception.ConflictException;
import com.sena.controllabs.exception.ResourceNotFoundException;
import com.sena.controllabs.repository.RoomRepository;
import com.sena.controllabs.service.RoomService;

@Service
@Transactional(readOnly = true)
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;

    public RoomServiceImpl(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @Override
    public List<RoomEntity> findAll() {
        return roomRepository.findAll();
    }

    @Override
    public List<RoomEntity> findByBloque(String bloque) {
        return roomRepository.findByBloque(bloque);
    }

    @Override
    public Optional<RoomEntity> findById(UUID id) {
        return roomRepository.findById(id);
    }

    @Override
    @Transactional
    public RoomEntity save(RoomEntity room) {
        if (room.getId() == null && roomRepository.existsByNombre(room.getNombre())) {
            throw new ConflictException("Ya existe un aula con el nombre '" + room.getNombre() + "'");
        }
        return roomRepository.save(room);
    }

    @Override
    @Transactional
    public RoomEntity patch(UUID id, RoomPatchRequest changes) {
        RoomEntity room = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Aula no encontrada: " + id));
        if (changes.totalPcs() != null) {
            room.setCapacidadPcs(changes.totalPcs());
        }
        if (changes.status() != null) {
            room.setEstado(changes.status());
        }
        return roomRepository.save(room);
    }

    @Override
    @Transactional
    public void deleteById(UUID id) {
        if (!roomRepository.existsById(id)) {
            throw new ResourceNotFoundException("Aula no encontrada: " + id);
        }
        roomRepository.deleteById(id);
    }
}