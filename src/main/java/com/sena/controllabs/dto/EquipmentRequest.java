package com.sena.controllabs.dto;

import java.util.UUID;

import com.sena.controllabs.entity.EquipmentEntity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record EquipmentRequest(
        @NotBlank(message = "La placa SENA es obligatoria")
        @Size(max = 50, message = "La placa SENA no puede superar 50 caracteres")
        String placaSena,

        @NotBlank(message = "El código de activo es obligatorio")
        @Size(max = 100, message = "El código de activo no puede superar 100 caracteres")
        String codigoActivo,

        @NotNull(message = "El tipo de equipo es obligatorio")
        EquipmentEntity.EquipmentType tipo,

        @NotNull(message = "El ambiente es obligatorio")
        UUID roomId
) {}