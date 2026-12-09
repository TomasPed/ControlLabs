package com.sena.controllabs.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.sena.controllabs.dto.IncidentPatchRequest;
import com.sena.controllabs.dto.IncidentRequest;
import com.sena.controllabs.dto.IncidentResponse;
import com.sena.controllabs.entity.IncidentEntity;
import com.sena.controllabs.service.IncidentService;

import jakarta.validation.Valid;

@RestController
public class IncidentController implements IncidentControllerApi {

    private final IncidentService incidentService;

    public IncidentController(IncidentService incidentService) {
        this.incidentService = incidentService;
    }

    @Override
    public ResponseEntity<IncidentResponse> createIncident(@Valid IncidentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(incidentService.create(request));
    }

    @Override
    public ResponseEntity<List<IncidentResponse>> getAllIncidents(IncidentEntity.IncidentStatus status) {
        return ResponseEntity.ok(incidentService.findAll(status));
    }

    @Override
    public ResponseEntity<IncidentResponse> getIncidentById(Long id) {
        return ResponseEntity.ok(incidentService.findById(id));
    }

    @Override
    public ResponseEntity<IncidentResponse> patchIncident(Long id, @Valid IncidentPatchRequest request) {
        return ResponseEntity.ok(incidentService.patch(id, request));
    }
}
