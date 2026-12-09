package com.sena.controllabs.controller;

import org.springframework.web.bind.annotation.RequestMapping;


import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.sena.controllabs.dto.LoanAcceptRequest;
import com.sena.controllabs.dto.LoanCreateRequest;
import com.sena.controllabs.dto.LoanResponse;

import jakarta.validation.Valid;

@SuppressWarnings("unused")
@RequestMapping("/loans")
public interface LoanControllerApi {

    // POST /api/v1/loans -> el guarda registra la entrega de la sala (201)
    @PostMapping
    ResponseEntity<LoanResponse> createLoan(@Valid @RequestBody LoanCreateRequest request);

    // GET /api/v1/loans?room=Laboratorio 1&startDate=2026-12-01 (filtros opcionales y combinables)
    @GetMapping
    ResponseEntity<List<LoanResponse>> getAllLoans(
            @RequestParam(required = false) String room,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate);

    // GET /api/v1/loans/{id}
    @GetMapping("/{id}")
    ResponseEntity<LoanResponse> getLoanById(@PathVariable Long id);

    // PUT /api/v1/loans/{id}/accept -> el instructor firma el acta (APROBADO_Y_FIRMADO)
    @PutMapping("/{id}/accept")
    ResponseEntity<LoanResponse> acceptLoan(@PathVariable Long id, @Valid @RequestBody LoanAcceptRequest request);
}