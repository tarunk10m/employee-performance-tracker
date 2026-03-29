package com.project.EmployeePerformanceTracker.dto;
import com.project.EmployeePerformanceTracker.entity.Employee;

import java.time.LocalDate;
public class EmployeeResponseDto {
    private Long id;
    private String name;
    private String department;
    private String role;
    private LocalDate joiningDate;
    private Double averageRating;

    public EmployeeResponseDto(Long id, String name, String department,
                               String role, LocalDate joiningDate,
                               Double averageRating) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.role = role;
        this.joiningDate = joiningDate;
        this.averageRating = averageRating;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getRole() {
        return role;
    }

    public LocalDate getJoiningDate() {
        return joiningDate;
    }

    public Double getAverageRating() {
        return averageRating;
    }

    public static EmployeeResponseDto fromEntity(Employee employee, Double averageRating) {
        return new EmployeeResponseDto(
                employee.getId(),
                employee.getName(),
                employee.getDepartment(),
                employee.getRole(),
                employee.getJoiningDate(),
                averageRating
        );
    }
}
