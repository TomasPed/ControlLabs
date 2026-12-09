package com.sena.controllabs.dto;

import com.sena.controllabs.entity.UserEntity;

import jakarta.validation.constraints.Size;

/** PATCH de usuarios: rol, estado (ACTIVE/INACTIVE), contraseña o nombre. Los null no se modifican. */
public record UserPatchRequest(
        @Size(min = 1, max = 150, message = "El nombre debe tener entre 1 y 150 caracteres")
        String nombre,

        UserEntity.UserRole rol,

        UserResponse.UserStatus status,

        @Size(min = 8, max = 72, message = "La contraseña debe tener entre 8 y 72 caracteres")
        String password
) {}
