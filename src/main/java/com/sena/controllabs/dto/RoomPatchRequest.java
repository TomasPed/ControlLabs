package com.sena.controllabs.dto;
import com.sena.controllabs.entity.RoomEntity;

import jakarta.validation.constraints.Min;

/** PATCH de ambientes: capacidad y/o estado operativo (los campos null no se modifican). */
public record RoomPatchRequest(
        @Min(value = 1, message = "El laboratorio debe tener al menos 1 PC")
        Integer totalPcs,

        RoomEntity.RoomStatus status
) {}
