package com.sena.controllabs.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sena.controllabs.entity.IncidentEntity;

@Repository
public interface IncidentRepository extends JpaRepository<IncidentEntity, Long> {

    List<IncidentEntity> findAllByOrderByCreatedAtDesc();

    List<IncidentEntity> findByEstadoOrderByCreatedAtDesc(IncidentEntity.IncidentStatus estado);

    long countByEstado(IncidentEntity.IncidentStatus estado);
}
