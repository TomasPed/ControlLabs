package com.sena.controllabs.dto;

import java.time.OffsetDateTime;
import java.util.UUID;

import com.sena.controllabs.entity.IncidentEntity;

public record IncidentResponse(
        Long id,
        UUID equipmentId,
        String equipment,
        UUID roomId,
        String room,
        UUID reportedBy,
        String descripcion,
        String prioridad,
        String estado,
        OffsetDateTime createdAt
) {

    /** Debe invocarse dentro de una transacción: las relaciones son LAZY. */
    public static IncidentResponse fromEntity(IncidentEntity incident) {
        return new IncidentResponse(
                incident.getId(),
                incident.getEquipment() == null ? null : incident.getEquipment().getId(),
                incident.getEquipment() == null ? null : incident.getEquipment().getPlacaSena(),
                incident.getRoom() == null ? null : incident.getRoom().getId(),
                incident.getRoom() == null ? null : incident.getRoom().getNombre(),
                incident.getReportedBy().getId(),
                incident.getDescripcion(),
                incident.getPrioridad().name(),
                incident.getEstado().name(),
                incident.getCreatedAt());
    }
}