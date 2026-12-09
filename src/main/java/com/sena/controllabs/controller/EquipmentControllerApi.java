package com.sena.controllabs.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.sena.controllabs.dto.EquipmentPatchRequest;
import com.sena.controllabs.dto.EquipmentRequest;
import com.sena.controllabs.dto.EquipmentResponse;

import jakarta.validation.Valid;

@RequestMapping("/equipments")
public interface EquipmentControllerApi {

    // POST /api/v1/equipments -> registra un equipo vinculado a un ambiente
    @PostMapping
    ResponseEntity<EquipmentResponse> createEquipment(@Valid @RequestBody EquipmentRequest request);

    // GET /api/v1/equipments?roomId=... (filtro opcional por laboratorio)
    @GetMapping
    ResponseEntity<List<EquipmentResponse>> getAllEquipments(@RequestParam(required = false) UUID roomId);

    // PATCH /api/v1/equipments/{id} -> cambio parcial de estado técnico (ej: MANTENIMIENTO)
    @PatchMapping("/{id}")
    ResponseEntity<EquipmentResponse> patchEquipment(@PathVariable UUID id,
     @Valid @RequestBody EquipmentPatchRequest request);
}
