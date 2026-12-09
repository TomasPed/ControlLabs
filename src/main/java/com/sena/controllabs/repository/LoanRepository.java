package com.sena.controllabs.repository;
import java.time.OffsetDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sena.controllabs.entity.LoanEntity;

@Repository
public interface LoanRepository extends JpaRepository<LoanEntity, Long> {

    List<LoanEntity> findAllByOrderByCreatedAtDesc();

    List<LoanEntity> findByRoomNombreIgnoreCaseOrderByCreatedAtDesc(String roomName);

    List<LoanEntity> findByFechaReciboGreaterThanEqualOrderByCreatedAtDesc(OffsetDateTime from);

    List<LoanEntity> findByRoomNombreIgnoreCaseAndFechaReciboGreaterThanEqualOrderByCreatedAtDesc(
            String roomName, OffsetDateTime from);

    long countByEstado(LoanEntity.LoanStatus estado);
}
