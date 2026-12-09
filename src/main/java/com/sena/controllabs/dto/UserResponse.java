package com.sena.controllabs.dto;

import java.time.OffsetDateTime;
import java.util.UUID;

import com.sena.controllabs.entity.UserEntity;

public record UserResponse(
        UUID id,
        String email,
        String nombre,
        String rol,
        UserStatus status,
        OffsetDateTime createdAt
) {

    /** Estado operativo expuesto por la API (se guarda como el booleano users.activo). */
    public enum UserStatus {
        ACTIVE, INACTIVE
    }

    public static UserResponse fromEntity(UserEntity user) {
        return new UserResponse(
                user.getId(),
                user.getEmail(),
                user.getNombre(),
                user.getRol().name(),
                Boolean.TRUE.equals(user.getActivo()) ? UserStatus.ACTIVE : UserStatus.INACTIVE,
                user.getCreatedAt());
    }
}