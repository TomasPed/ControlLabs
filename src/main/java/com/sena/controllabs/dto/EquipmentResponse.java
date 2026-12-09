package com.sena.controllabs.dto;
import java.util.UUID;

import com.sena.controllabs.entity.EquipmentEntity;

public record EquipmentResponse(
        UUID id,
        String placaSena,
        String codigoActivo,
        String tipo,
        UUID roomId,
        String room,
        String estado
) {

    /** Debe invocarse dentro de una transacción: la relación con el ambiente es LAZY. */
    public static EquipmentResponse fromEntity(EquipmentEntity equipment) {
        return new EquipmentResponse(
                equipment.getId(),
                equipment.getPlacaSena(),
                equipment.getCodigoActivo(),
                equipment.getTipo().name(),
                equipment.getRoom().getId(),
                equipment.getRoom().getNombre(),
                equipment.getEstado().name());
    }
}