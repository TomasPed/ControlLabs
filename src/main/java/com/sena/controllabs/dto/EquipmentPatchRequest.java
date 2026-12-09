package com.sena.controllabs.dto;
import java.util.UUID;

import com.sena.controllabs.entity.EquipmentEntity;

/** PATCH de equipos: estado técnico y/o traslado a otro ambiente. Los null no se modifican. */
public record EquipmentPatchRequest(
        EquipmentEntity.EquipmentStatus estado,
        UUID roomId
) {}