package com.sena.controllabs.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Firma digital del instructor sobre el acta, con observaciones opcionales. */
public record LoanAcceptRequest(
        @NotBlank(message = "Debe indicar el nombre del instructor que firma el acta")
        String instructorName,

        @Size(max = 500, message = "Las observaciones no pueden superar 500 caracteres")
        String observations
) {}
