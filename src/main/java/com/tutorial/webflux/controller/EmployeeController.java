package com.tutorial.webflux.controller;

import com.tutorial.webflux.dto.EmployeeDto;
import com.tutorial.webflux.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/employees")
@AllArgsConstructor
public class EmployeeController {
    private EmployeeService employeeService;

    //Build Reactive Save Employee API
    @PostMapping
    @ResponseStatus(value = HttpStatus.CREATED)
    public Mono<EmployeeDto> saveEmployee(@RequestBody EmployeeDto employeeDto){
        return employeeService.saveEmployee(employeeDto);
    }

    //Build reactive rest API
    @GetMapping("/{id}")
    public Mono<EmployeeDto> getEmployee(@PathVariable String id){
        return employeeService.getEmployee(id);
    }

    @GetMapping
    public Flux<EmployeeDto> getAllEmployee(){
        return employeeService.getAllEmployee();
    }

    //Build Reactive Update Employee API
    @PutMapping("/{id}")
    public Mono<EmployeeDto> updateEmployee(@RequestBody EmployeeDto employeeDto,@PathVariable String id){
            return employeeService.updateEmployee(employeeDto,id);
    }

    //Build Reactive Delete Employee API
    @DeleteMapping("/{id}")
    @ResponseStatus(value = HttpStatus.NO_CONTENT)
    public Mono<Void> deleteEmployee(@PathVariable String id){
        return employeeService.deleteEmployee(id);
    }
}
