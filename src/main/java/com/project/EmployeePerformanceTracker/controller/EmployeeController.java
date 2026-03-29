package com.project.EmployeePerformanceTracker.controller;

import com.project.EmployeePerformanceTracker.dto.ApiResponse;
import com.project.EmployeePerformanceTracker.dto.EmployeeResponseDto;
import com.project.EmployeePerformanceTracker.dto.ErrorDto;
import com.project.EmployeePerformanceTracker.entity.Employee;
import com.project.EmployeePerformanceTracker.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

@PostMapping
public ResponseEntity<ApiResponse<EmployeeResponseDto>> createEmployee(
        @Valid @RequestBody Employee employee) {
    try {
        Employee saved = employeeService.createEmployee(employee);
        // Convert to DTO with averageRating = null initially
        EmployeeResponseDto dto = EmployeeResponseDto.fromEntity(saved, null);
        return ResponseEntity.ok(ApiResponse.success(dto));
    } catch (Exception e) {
        List<ErrorDto> errors = List.of(new ErrorDto("EMPLOYEE_CREATE_ERROR", e.getMessage()));
        return ResponseEntity.status(500).body(ApiResponse.failure(errors));
    }
}


    @GetMapping
    public ResponseEntity<ApiResponse<List<EmployeeResponseDto>>> filterEmployees(
            @RequestParam(required = false) String department,
            @RequestParam(required = false) Double minRating) {
        try {
            List<EmployeeResponseDto> employees = employeeService.filterEmployees(department, minRating);
            return ResponseEntity.ok(ApiResponse.success(employees));
        } catch (Exception e) {
            List<ErrorDto> errors = List.of(new ErrorDto("EMPLOYEE_FILTER_ERROR", e.getMessage()));
            return ResponseEntity.status(500).body(ApiResponse.failure(errors));
        }
    }
}
