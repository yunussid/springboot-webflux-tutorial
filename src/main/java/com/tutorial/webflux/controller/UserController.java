package com.tutorial.webflux.controller;

import com.tutorial.webflux.dto.UserDto;
import com.tutorial.webflux.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    private final UserService userService;

    // Create a new user
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<UserDto> createUser(@Valid @RequestBody UserDto userDto) {
        log.info("REST request to create user: {}", userDto.getEmail());
        return userService.createUser(userDto);
    }

    // Get user by ID
    @GetMapping("/{id}")
    public Mono<ResponseEntity<UserDto>> getUserById(@PathVariable String id) {
        log.info("REST request to get user by ID: {}", id);
        return userService.getUserById(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    // Get user by email
    @GetMapping("/email/{email}")
    public Mono<ResponseEntity<UserDto>> getUserByEmail(@PathVariable String email) {
        log.info("REST request to get user by email: {}", email);
        return userService.getUserByEmail(email)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    // Get all users
    @GetMapping
    public Flux<UserDto> getAllUsers() {
        log.info("REST request to get all users");
        return userService.getAllUsers();
    }

    // Get all active users
    @GetMapping("/active")
    public Flux<UserDto> getActiveUsers() {
        log.info("REST request to get active users");
        return userService.getActiveUsers();
    }

    // Update user
    @PutMapping("/{id}")
    public Mono<ResponseEntity<UserDto>> updateUser(@PathVariable String id,
                                                     @Valid @RequestBody UserDto userDto) {
        log.info("REST request to update user with ID: {}", id);
        return userService.updateUser(id, userDto)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    // Delete user
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deleteUser(@PathVariable String id) {
        log.info("REST request to delete user with ID: {}", id);
        return userService.deleteUser(id);
    }

    // Search users by name
    @GetMapping("/search")
    public Flux<UserDto> searchUsers(@RequestParam String name) {
        log.info("REST request to search users by name: {}", name);
        return userService.searchUsersByName(name);
    }

    // Activate user
    @PatchMapping("/{id}/activate")
    public Mono<ResponseEntity<UserDto>> activateUser(@PathVariable String id) {
        log.info("REST request to activate user with ID: {}", id);
        return userService.activateUser(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    // Deactivate user
    @PatchMapping("/{id}/deactivate")
    public Mono<ResponseEntity<UserDto>> deactivateUser(@PathVariable String id) {
        log.info("REST request to deactivate user with ID: {}", id);
        return userService.deactivateUser(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }
}
