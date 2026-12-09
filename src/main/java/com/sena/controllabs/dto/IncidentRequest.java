package com.sena.controllabs.dto;

import java.util.UUID;

import com.sena.controllabs.entity.IncidentEntity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/** Debe indicar equipmentId, roomId o ambos (regla validada en el servicio). */
public record IncidentRequest(
        UUID equipmentId,

        UUID roomId,

        @NotNull(message = "El usuario que reporta es obligatorio")
        UUID reportedBy,

        @NotBlank(message = "La descripción es obligatoria")
        String descripcion,

        @NotNull(message = "La prioridad es obligatoria (BAJA, MEDIA o ALTA)")
        IncidentEntity.IncidentPriority prioridad
) {}
