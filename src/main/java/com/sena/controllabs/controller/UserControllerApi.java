package com.sena.controllabs.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.sena.controllabs.dto.UserCreateRequest;
import com.sena.controllabs.dto.UserPatchRequest;
import com.sena.controllabs.dto.UserResponse;
import com.sena.controllabs.entity.UserEntity;

import jakarta.validation.Valid;

@RequestMapping("/users")
public interface UserControllerApi {

    // GET /api/v1/users?rol=INSTRUCTOR
    @GetMapping
    ResponseEntity<List<UserResponse>> getAllUsers(@RequestParam(required = false) UserEntity.UserRole rol);

    // GET /api/v1/users/{id}
    @GetMapping("/{id}")
    ResponseEntity<UserResponse> getUserById(@PathVariable UUID id);

    // POST /api/v1/users
    @PostMapping
    ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserCreateRequest request);

    // PATCH /api/v1/users/{id}  (rol, status, password, nombre)
    @PatchMapping("/{id}")
    ResponseEntity<UserResponse> patchUser(@PathVariable UUID id, @Valid @RequestBody UserPatchRequest request);

    // DELETE /api/v1/users/{id}  -> borrado LÓGICO (status = INACTIVE), responde 204
    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteUser(@PathVariable UUID id);
}
