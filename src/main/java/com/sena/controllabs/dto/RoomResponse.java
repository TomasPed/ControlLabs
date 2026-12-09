package com.sena.controllabs.dto;

import java.util.UUID;

import com.sena.controllabs.entity.RoomEntity;

import java.time.LocalDateTime;

public record RoomResponse(
        UUID id,
        String code,
        String name,
        Integer totalPcs,
        String locationBlock,
        String status,
        LocalDateTime createdAt
) {
    public static RoomResponse fromEntity(RoomEntity entity) {
        return new RoomResponse(
                entity.getId(),
                entity.getNombre(),
                entity.getNombre(),
                entity.getCapacidadPcs(),
                entity.getBloque(),
                entity.getEstado().name(),
                null
        );
    }
}

