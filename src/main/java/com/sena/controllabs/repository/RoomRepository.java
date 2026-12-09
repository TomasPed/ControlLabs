package com.sena.controllabs.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sena.controllabs.entity.RoomEntity;

@Repository
public interface RoomRepository extends JpaRepository<RoomEntity, UUID> {

    List<RoomEntity> findByBloque(String bloque);

    Optional<RoomEntity> findByNombreIgnoreCase(String nombre);

    boolean existsByNombre(String nombre);

    long countByEstado(RoomEntity.RoomStatus estado);
}
