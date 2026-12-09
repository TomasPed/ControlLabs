package com.sena.controllabs.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.sena.controllabs.dto.UserCreateRequest;
import com.sena.controllabs.dto.UserPatchRequest;
import com.sena.controllabs.entity.UserEntity;

public interface UserService {

    List<UserEntity> findAll(UserEntity.UserRole rol);

    Optional<UserEntity> findById(UUID id);

    UserEntity create(UserCreateRequest request);

    UserEntity patch(UUID id, UserPatchRequest changes);

    /** Borrado lógico: el usuario queda INACTIVE, el registro se conserva. */
    void deactivate(UUID id);
}
