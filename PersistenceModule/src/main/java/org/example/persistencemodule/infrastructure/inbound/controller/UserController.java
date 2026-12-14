package org.example.persistencemodule.infrastructure.inbound.controller;

import lombok.experimental.ExtensionMethod;
import org.example.shared.domain.UserModel;
import org.example.shared.dto.UserResponse;
import org.example.shared.port.in.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
//@ExtensionMethod(UserMapper.class)
public class UserController {

    private final UserService service;

    @Autowired
    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public ResponseEntity<UserResponse> createUser(
//            @RequestBody CreateUserRequest user
    ) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable UUID id) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @GetMapping("/by-company/{companyId}")
    public ResponseEntity<List<UserResponse>> getByCompany(@PathVariable UUID companyId) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @GetMapping("/by-parent/{parentId}")
    public ResponseEntity<List<UserResponse>> getByParent(@PathVariable UUID parentId) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @GetMapping("/by-login/{login}")
    public ResponseEntity<UserResponse> getByLogin(@PathVariable String login) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable UUID id
//            @RequestBody UpdateUserRequest user
    ) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable UUID id) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @GetMapping("/{id}/exists")
    public ResponseEntity<Boolean> existsUser(@PathVariable UUID id) {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}