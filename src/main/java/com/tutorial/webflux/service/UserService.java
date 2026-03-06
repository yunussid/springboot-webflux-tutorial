package com.tutorial.webflux.service;

import com.tutorial.webflux.dto.UserDto;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UserService {

    // Create a new user
    Mono<UserDto> createUser(UserDto userDto);

    // Get user by ID
    Mono<UserDto> getUserById(String id);

    // Get user by email
    Mono<UserDto> getUserByEmail(String email);

    // Get all users
    Flux<UserDto> getAllUsers();

    // Get all active users
    Flux<UserDto> getActiveUsers();

    // Update user
    Mono<UserDto> updateUser(String id, UserDto userDto);

    // Delete user
    Mono<Void> deleteUser(String id);

    // Search users by name
    Flux<UserDto> searchUsersByName(String name);

    // Activate user
    Mono<UserDto> activateUser(String id);

    // Deactivate user
    Mono<UserDto> deactivateUser(String id);
}
