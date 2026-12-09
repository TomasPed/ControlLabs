package com.sena.controllabs.dto;

import java.time.OffsetDateTime;
import java.util.UUID;

import com.sena.controllabs.entity.LoanEntity;

public record LoanResponse(
        Long id,
        UUID roomId,
        String room,
        Integer totalPcs,
        Integer mouses,
        Integer keyboards,
        Integer chargers,
        OffsetDateTime receivedAt,
        Integer tvs,
        Boolean tvRemote,
        String instructorName,
        String instructorPhone,
        String guardaName,
        String status,
        String observations,
        OffsetDateTime createdAt,
        OffsetDateTime acceptedAt
) {

    /** Debe invocarse dentro de una transacción: la relación con el aula es LAZY. */
    public static LoanResponse fromEntity(LoanEntity loan) {
        return new LoanResponse(
                loan.getId(),
                loan.getRoom().getId(),
                loan.getRoom().getNombre(),
                loan.getTotalPcs(),
                loan.getMouses(),
                loan.getTeclados(),
                loan.getCargadores(),
                loan.getFechaRecibo(),
                loan.getTvs(),
                loan.getControlTv(),
                loan.getInstructorNombre(),
                loan.getInstructorTelefono(),
                loan.getGuardaNombre(),
                loan.getEstado().name(),
                loan.getObservaciones(),
                loan.getCreatedAt(),
                loan.getAcceptedAt());
    }
}