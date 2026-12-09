package com.sena.controllabs.service;

import java.time.LocalDate;
import java.util.List;

import com.sena.controllabs.dto.LoanAcceptRequest;
import com.sena.controllabs.dto.LoanCreateRequest;
import com.sena.controllabs.dto.LoanResponse;

/**
 * Fachada del flujo de actas de entrega. Devuelve DTOs (no entidades) porque la relación
 * con el aula es LAZY y open-in-view está desactivado.
 */
public interface LoanService {

    /** Filtros opcionales y combinables: nombre del aula y fecha de recibo desde startDate. */
    List<LoanResponse> findAll(String room, LocalDate startDate);

    LoanResponse findById(Long id);

    LoanResponse create(LoanCreateRequest request);

    LoanResponse accept(Long id, LoanAcceptRequest request);
}