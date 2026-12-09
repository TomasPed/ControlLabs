package com.sena.controllabs.service;


import java.util.List;
import java.util.UUID;

import com.sena.controllabs.dto.EquipmentPatchRequest;
import com.sena.controllabs.dto.EquipmentRequest;
import com.sena.controllabs.dto.EquipmentResponse;

public interface EquipmentService {

    List<EquipmentResponse> findAll(UUID roomId);

    EquipmentResponse create(EquipmentRequest request);

    EquipmentResponse patch(UUID id, EquipmentPatchRequest changes);
}
