package com.sena.controllabs.entity;

import java.time.OffsetDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Acta de entrega de una sala, según el formato físico del SENA. */
@Entity
@Table(name = "loans")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class LoanEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", nullable = false)
    private RoomEntity room;

    @Column(name = "total_pcs", nullable = false)
    private Integer totalPcs;

    @Column(nullable = false)
    private Integer mouses;

    @Column(nullable = false)
    private Integer teclados;

    @Column(nullable = false)
    private Integer cargadores;

    @Column(name = "fecha_recibo", nullable = false)
    private OffsetDateTime fechaRecibo;

    @Column(nullable = false)
    private Integer tvs;

    @Column(name = "control_tv", nullable = false)
    private Boolean controlTv;

    @Column(name = "instructor_nombre", nullable = false, length = 150)
    private String instructorNombre;

    @Column(name = "instructor_telefono", nullable = false, length = 30)
    private String instructorTelefono;

    @Column(name = "guarda_nombre", nullable = false, length = 150)
    private String guardaNombre;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 24)
    private LoanStatus estado = LoanStatus.PENDIENTE_APROBACION;

    @Column(length = 500)
    private String observaciones;

    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt = OffsetDateTime.now();

    @Column(name = "accepted_at")
    private OffsetDateTime acceptedAt;

    public enum LoanStatus {
        PENDIENTE_APROBACION, APROBADO_Y_FIRMADO
    }
}
