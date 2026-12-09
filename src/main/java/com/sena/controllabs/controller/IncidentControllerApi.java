package com.sena.controllabs.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.sena.controllabs.dto.IncidentPatchRequest;
import com.sena.controllabs.dto.IncidentRequest;
import com.sena.controllabs.dto.IncidentResponse;
import com.sena.controllabs.entity.IncidentEntity;

import jakarta.validation.Valid;

@RequestMapping("/incidents")
public interface IncidentControllerApi {

    // POST /api/v1/incidents -> reporta una novedad de un equipo o ambiente
    @PostMapping
    ResponseEntity<IncidentResponse> createIncident(@Valid @RequestBody IncidentRequest request);

    // GET /api/v1/incidents?status=PENDING (filtro opcional)
    @GetMapping
    ResponseEntity<List<IncidentResponse>> getAllIncidents(
            @RequestParam(required = false) IncidentEntity.IncidentStatus status);

    // GET /api/v1/incidents/{id}
    @GetMapping("/{id}")
    ResponseEntity<IncidentResponse> getIncidentById(@PathVariable Long id);

    // PATCH /api/v1/incidents/{id} -> PENDING -> IN_PROCESS -> RESOLVED
    @PatchMapping("/{id}")
    ResponseEntity<IncidentResponse> patchIncident(@PathVariable Long id,
      @Valid @RequestBody IncidentPatchRequest request);
}
