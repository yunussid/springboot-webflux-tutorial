package com.tutorial.webflux.service.impl;

import com.tutorial.webflux.dto.UserDto;
import com.tutorial.webflux.exception.ResourceNotFoundException;
import com.tutorial.webflux.exception.DuplicateResourceException;
import com.tutorial.webflux.model.User;
import com.tutorial.webflux.repository.UserRepository;
import com.tutorial.webflux.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public Mono<UserDto> createUser(UserDto userDto) {
        log.info("Creating user with email: {}", userDto.getEmail());

        return userRepository.existsByEmail(userDto.getEmail())
                .flatMap(exists -> {
                    if (exists) {
                        return Mono.error(new DuplicateResourceException("User with email " + userDto.getEmail() + " already exists"));
                    }
                    User user = mapToEntity(userDto);
                    user.setActive(true);
                    return userRepository.save(user)
                            .map(this::mapToDto);
                });
    }

    @Override
    public Mono<UserDto> getUserById(String id) {
        log.info("Fetching user by ID: {}", id);

        return userRepository.findById(id)
                .map(this::mapToDto)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("User not found with ID: " + id)));
    }

    @Override
    public Mono<UserDto> getUserByEmail(String email) {
        log.info("Fetching user by email: {}", email);

        return userRepository.findByEmail(email)
                .map(this::mapToDto)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("User not found with email: " + email)));
    }

    @Override
    public Flux<UserDto> getAllUsers() {
        log.info("Fetching all users");

        return userRepository.findAll()
                .map(this::mapToDto);
    }

    @Override
    public Flux<UserDto> getActiveUsers() {
        log.info("Fetching all active users");

        return userRepository.findByActiveTrue()
                .map(this::mapToDto);
    }

    @Override
    public Mono<UserDto> updateUser(String id, UserDto userDto) {
        log.info("Updating user with ID: {}", id);

        return userRepository.findById(id)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("User not found with ID: " + id)))
                .flatMap(existingUser -> {
                    existingUser.setFirstName(userDto.getFirstName());
                    existingUser.setLastName(userDto.getLastName());
                    existingUser.setEmail(userDto.getEmail());
                    existingUser.setPhone(userDto.getPhone());
                    return userRepository.save(existingUser);
                })
                .map(this::mapToDto);
    }

    @Override
    public Mono<Void> deleteUser(String id) {
        log.info("Deleting user with ID: {}", id);

        return userRepository.findById(id)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("User not found with ID: " + id)))
                .flatMap(userRepository::delete);
    }

    @Override
    public Flux<UserDto> searchUsersByName(String name) {
        log.info("Searching users by name: {}", name);

        Flux<User> byFirstName = userRepository.findByFirstNameContainingIgnoreCase(name);
        Flux<User> byLastName = userRepository.findByLastNameContainingIgnoreCase(name);

        return Flux.merge(byFirstName, byLastName)
                .distinct()
                .map(this::mapToDto);
    }

    @Override
    public Mono<UserDto> activateUser(String id) {
        log.info("Activating user with ID: {}", id);

        return userRepository.findById(id)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("User not found with ID: " + id)))
                .flatMap(user -> {
                    user.setActive(true);
                    return userRepository.save(user);
                })
                .map(this::mapToDto);
    }

    @Override
    public Mono<UserDto> deactivateUser(String id) {
        log.info("Deactivating user with ID: {}", id);

        return userRepository.findById(id)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("User not found with ID: " + id)))
                .flatMap(user -> {
                    user.setActive(false);
                    return userRepository.save(user);
                })
                .map(this::mapToDto);
    }

    // Helper method: Entity to DTO
    private UserDto mapToDto(User user) {
        return UserDto.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .active(user.isActive())
                .build();
    }

    // Helper method: DTO to Entity
    private User mapToEntity(UserDto userDto) {
        return User.builder()
                .firstName(userDto.getFirstName())
                .lastName(userDto.getLastName())
                .email(userDto.getEmail())
                .phone(userDto.getPhone())
                .active(userDto.isActive())
                .build();
    }
}
