package com.tutorial.webflux.repository;

import com.tutorial.webflux.model.User;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface UserRepository extends ReactiveMongoRepository<User, String> {

    // Find user by email
    Mono<User> findByEmail(String email);

    // Find all active users
    Flux<User> findByActiveTrue();

    // Find all inactive users
    Flux<User> findByActiveFalse();

    // Search users by first name (case insensitive)
    Flux<User> findByFirstNameContainingIgnoreCase(String firstName);

    // Search users by last name (case insensitive)
    Flux<User> findByLastNameContainingIgnoreCase(String lastName);

    // Check if email exists
    Mono<Boolean> existsByEmail(String email);
}
