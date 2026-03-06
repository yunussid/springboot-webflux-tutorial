package com.tutorial.webflux.repository;

import com.tutorial.webflux.entity.Employee;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface EmployeeRepository extends ReactiveCrudRepository<Employee, String> {

    // Find employee by email
    Mono<Employee> findByEmail(String email);

    // Find employees by department
    Flux<Employee> findByDepartment(String department);

    // Check if email exists
    Mono<Boolean> existsByEmail(String email);
}
