package com.sena.controllabs.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.controllabs.dto.UserCreateRequest;
import com.sena.controllabs.dto.UserPatchRequest;
import com.sena.controllabs.dto.UserResponse.UserStatus;
import com.sena.controllabs.entity.UserEntity;
import com.sena.controllabs.exception.ConflictException;
import com.sena.controllabs.exception.ResourceNotFoundException;
import com.sena.controllabs.repository.UserRepository;
import com.sena.controllabs.security.PasswordHasher;
import com.sena.controllabs.service.UserService;

@Service
@Transactional(readOnly = true)
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;

    public UserServiceImpl(UserRepository userRepository, PasswordHasher passwordHasher) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
    }

    @Override
    public List<UserEntity> findAll(UserEntity.UserRole rol) {
        return rol == null ? userRepository.findAll() : userRepository.findByRol(rol);
    }

    @Override
    public Optional<UserEntity> findById(UUID id) {
        return userRepository.findById(id);
    }

    @Override
    @Transactional
    public UserEntity create(UserCreateRequest request) {
        UserEntity user = request.toEntity();
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new ConflictException("Ya existe un usuario con el correo " + user.getEmail());
        }
        if (request.password() != null) {
            user.setPasswordHash(passwordHasher.hash(request.password()));
        }
        return userRepository.save(user);
    }

    @Override
    @Transactional
    public UserEntity patch(UUID id, UserPatchRequest changes) {
        UserEntity user = getUser(id);

        if (changes.nombre() != null) {
            user.setNombre(changes.nombre().trim());
        }
        if (changes.rol() != null) {
            user.setRol(changes.rol());
        }
        if (changes.status() != null) {
            user.setActivo(changes.status() == UserStatus.ACTIVE);
        }
        if (changes.password() != null) {
            user.setPasswordHash(passwordHasher.hash(changes.password()));
        }
        return userRepository.save(user);
    }

    @Override
    @Transactional
    public void deactivate(UUID id) {
        UserEntity user = getUser(id);
        user.setActivo(false);
        userRepository.save(user);
    }

    private UserEntity getUser(UUID id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado: " + id));
    }
}
