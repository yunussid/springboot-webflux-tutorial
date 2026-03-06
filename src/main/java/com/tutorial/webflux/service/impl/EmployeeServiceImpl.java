package com.tutorial.webflux.service.impl;

import com.tutorial.webflux.dto.EmployeeDto;
import com.tutorial.webflux.entity.Employee;
import com.tutorial.webflux.mapper.EmployeeMapper;
import com.tutorial.webflux.repository.EmployeeRepository;
import com.tutorial.webflux.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeRepository employeeRepository;

//    public EmployeeServiceImpl(EmployeeRepository employeeRepository){
//        this.employeeRepository = employeeRepository;
//    }

    @Override
    public Mono<EmployeeDto> saveEmployee(EmployeeDto employeeDto) {
        Employee employee= EmployeeMapper.mapToEmployee(employeeDto);
        Mono<Employee> savedEmp=employeeRepository.save(employee);
        return savedEmp.map((employee1 -> EmployeeMapper.toDto(employee1)));
    }

    @Override
    public Mono<EmployeeDto> getEmployee(String id) {
        Mono<Employee> employeeMono = employeeRepository.findById(id);
        return employeeMono.map(employee -> EmployeeMapper.toDto(employee));
    }

    @Override
    public Flux<EmployeeDto> getAllEmployee() {
        Flux<Employee> employeeFlux = employeeRepository.findAll();
        return employeeFlux.map(employee -> EmployeeMapper.toDto(employee));
    }

    @Override
    public Mono<EmployeeDto> updateEmployee(EmployeeDto employeeDto, String id) {
        Mono<Employee> existingEmployeeMono = employeeRepository.findById(id);

        return existingEmployeeMono.flatMap(existingEmployee -> {
            existingEmployee.setFirstName(employeeDto.getFirstName());
            existingEmployee.setLastName(employeeDto.getLastName());
            existingEmployee.setEmail(employeeDto.getEmail());
            return employeeRepository.save(existingEmployee);
        }).map(updatedEmployee -> EmployeeMapper.toDto(updatedEmployee));

    }

    @Override
    public Mono<Void> deleteEmployee(String id) {
        return employeeRepository.deleteById(id);
    }
}
