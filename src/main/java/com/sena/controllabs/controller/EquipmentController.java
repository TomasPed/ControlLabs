package com.sena.controllabs.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.sena.controllabs.dto.EquipmentPatchRequest;
import com.sena.controllabs.dto.EquipmentRequest;
import com.sena.controllabs.dto.EquipmentResponse;
import com.sena.controllabs.service.EquipmentService;

import jakarta.validation.Valid;

@RestController
public class EquipmentController implements EquipmentControllerApi {

    private final EquipmentService equipmentService;

    public EquipmentController(EquipmentService equipmentService) {
        this.equipmentService = equipmentService;
    }

    @Override
    public ResponseEntity<EquipmentResponse> createEquipment(@Valid EquipmentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(equipmentService.create(request));
    }

    @Override
    public ResponseEntity<List<EquipmentResponse>> getAllEquipments(UUID roomId) {
        return ResponseEntity.ok(equipmentService.findAll(roomId));
    }

    @Override
    public ResponseEntity<EquipmentResponse> patchEquipment(UUID id, @Valid EquipmentPatchRequest request) {
        return ResponseEntity.ok(equipmentService.patch(id, request));
    }
}
