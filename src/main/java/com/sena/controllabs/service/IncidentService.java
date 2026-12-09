package com.sena.controllabs.service;

import java.util.List;

import com.sena.controllabs.dto.IncidentPatchRequest;
import com.sena.controllabs.dto.IncidentRequest;
import com.sena.controllabs.dto.IncidentResponse;
import com.sena.controllabs.entity.IncidentEntity;

public interface IncidentService {

    List<IncidentResponse> findAll(IncidentEntity.IncidentStatus status);

    IncidentResponse findById(Long id);

    IncidentResponse create(IncidentRequest request);

    IncidentResponse patch(Long id, IncidentPatchRequest changes);
}
