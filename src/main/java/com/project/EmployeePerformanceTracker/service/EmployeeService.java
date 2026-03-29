package com.project.EmployeePerformanceTracker.service;

import com.project.EmployeePerformanceTracker.dto.EmployeeResponseDto;
import com.project.EmployeePerformanceTracker.entity.Employee;
import com.project.EmployeePerformanceTracker.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Employee getEmployee(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    public List<EmployeeResponseDto> filterEmployees(String department, Double minRating) {
        return employeeRepository.filterEmployees(department, minRating);
    }
}
