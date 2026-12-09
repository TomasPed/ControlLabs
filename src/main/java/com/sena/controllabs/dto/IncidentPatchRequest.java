package com.sena.controllabs.dto;
import com.sena.controllabs.entity.IncidentEntity;

/** PATCH de novedades: avanza el estado (PENDING -> IN_PROCESS -> RESOLVED) y/o cambia la prioridad. */
public record IncidentPatchRequest(
        IncidentEntity.IncidentStatus estado,
        IncidentEntity.IncidentPriority prioridad
) {}
