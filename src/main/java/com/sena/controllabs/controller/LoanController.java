package com.sena.controllabs.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.sena.controllabs.dto.LoanAcceptRequest;
import com.sena.controllabs.dto.LoanCreateRequest;
import com.sena.controllabs.dto.LoanResponse;
import com.sena.controllabs.service.LoanService;

import jakarta.validation.Valid;

@RestController
public class LoanController implements LoanControllerApi {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @Override
    public ResponseEntity<LoanResponse> createLoan(@Valid LoanCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(loanService.create(request));
    }

    @Override
    public ResponseEntity<List<LoanResponse>> getAllLoans(String room, LocalDate startDate) {
        return ResponseEntity.ok(loanService.findAll(room, startDate));
    }

    @Override
    public ResponseEntity<LoanResponse> getLoanById(Long id) {
        return ResponseEntity.ok(loanService.findById(id));
    }

    @Override
    public ResponseEntity<LoanResponse> acceptLoan(Long id, @Valid LoanAcceptRequest request) {
        return ResponseEntity.ok(loanService.accept(id, request));
    }
}

