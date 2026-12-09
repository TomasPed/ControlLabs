package com.sena.controllabs.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sena.controllabs.entity.EquipmentEntity;

@Repository
public interface EquipmentRepository extends JpaRepository<EquipmentEntity, UUID> {

    List<EquipmentEntity> findByRoomId(UUID roomId);

    boolean existsByPlacaSena(String placaSena);

    boolean existsByCodigoActivo(String codigoActivo);

    long countByEstado(EquipmentEntity.EquipmentStatus estado);
}
