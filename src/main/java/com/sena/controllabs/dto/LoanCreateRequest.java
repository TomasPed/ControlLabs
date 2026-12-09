package com.sena.controllabs.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** Formato físico de entrega de sala del SENA. */
public record LoanCreateRequest(
        @NotBlank(message = "El aula es obligatoria")
        String room,

        @NotNull(message = "El total de PCs es obligatorio")
        @Min(value = 1, message = "El total de PCs debe ser al menos 1")
        Integer totalPcs,

        @NotNull(message = "La cantidad de mouses es obligatoria")
        @Min(value = 0, message = "La cantidad de mouses no puede ser negativa")
        Integer mouses,

        @NotNull(message = "La cantidad de teclados es obligatoria")
        @Min(value = 0, message = "La cantidad de teclados no puede ser negativa")
        Integer keyboards,

        @NotNull(message = "La cantidad de cargadores es obligatoria")
        @Min(value = 0, message = "La cantidad de cargadores no puede ser negativa")
        Integer chargers,

        @NotNull(message = "La fecha y hora de recibo son obligatorias")
        LocalDateTime receivedAt,

        @NotNull(message = "La cantidad de TVs es obligatoria")
        @Min(value = 0, message = "La cantidad de TVs no puede ser negativa")
        Integer tvs,

        @NotNull(message = "Debe indicar si se entrega el control de TV")
        Boolean tvRemote,

        @NotBlank(message = "El nombre del instructor es obligatorio")
        @Size(max = 150, message = "El nombre del instructor no puede superar 150 caracteres")
        String instructorName,

        @NotBlank(message = "El teléfono del instructor es obligatorio")
        @Size(max = 30, message = "El teléfono del instructor no puede superar 30 caracteres")
        String instructorPhone,

        @NotBlank(message = "El nombre del guarda es obligatorio")
        @Size(max = 150, message = "El nombre del guarda no puede superar 150 caracteres")
        String guardaName
) {}