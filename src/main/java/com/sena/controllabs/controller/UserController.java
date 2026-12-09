package com.sena.controllabs.controller;
import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.sena.controllabs.dto.UserCreateRequest;
import com.sena.controllabs.dto.UserPatchRequest;
import com.sena.controllabs.dto.UserResponse;
import com.sena.controllabs.entity.UserEntity;
import com.sena.controllabs.service.UserService;

import jakarta.validation.Valid;

@RestController
public class UserController implements UserControllerApi {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @Override
    public ResponseEntity<List<UserResponse>> getAllUsers(UserEntity.UserRole rol) {
        return ResponseEntity.ok(userService.findAll(rol).stream().map(UserResponse::fromEntity).toList());
    }

    @Override
    public ResponseEntity<UserResponse> getUserById(UUID id) {
        return userService.findById(id)
                .map(UserResponse::fromEntity)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<UserResponse> createUser(@Valid UserCreateRequest request) {
        UserEntity saved = userService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(UserResponse.fromEntity(saved));
    }

    @Override
    public ResponseEntity<UserResponse> patchUser(UUID id, @Valid UserPatchRequest request) {
        return ResponseEntity.ok(UserResponse.fromEntity(userService.patch(id, request)));
    }

    @Override
    public ResponseEntity<Void> deleteUser(UUID id) {
        userService.deactivate(id);
        return ResponseEntity.noContent().build();
    }
}
