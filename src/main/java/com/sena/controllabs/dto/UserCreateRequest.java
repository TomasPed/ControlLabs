package com.sena.controllabs.dto;

import com.sena.controllabs.entity.UserEntity;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserCreateRequest(
        @NotBlank(message = "El correo es obligatorio")
        @Email(message = "El correo no tiene un formato válido")
        @Size(max = 255, message = "El correo no puede superar 255 caracteres")
        String email,

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 150, message = "El nombre no puede superar 150 caracteres")
        String nombre,

        @NotNull(message = "El rol es obligatorio (ADMIN, GUARDA o INSTRUCTOR)")
        UserEntity.UserRole rol,

        /** Opcional: si viene informada se guarda únicamente su hash. */
        @Size(min = 8, max = 72, message = "La contraseña debe tener entre 8 y 72 caracteres")
        String password
) {

    public UserEntity toEntity() {
        UserEntity entity = new UserEntity();
        entity.setEmail(email.trim().toLowerCase());
        entity.setNombre(nombre.trim());
        entity.setRol(rol);
        entity.setActivo(true);
        return entity;
    }
}