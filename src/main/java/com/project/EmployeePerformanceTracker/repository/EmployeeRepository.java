package com.project.EmployeePerformanceTracker.repository;

import com.project.EmployeePerformanceTracker.dto.EmployeeResponseDto;
import com.project.EmployeePerformanceTracker.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    @Query("""
    SELECT new com.project.EmployeePerformanceTracker.dto.EmployeeResponseDto(
        e.id,
        e.name,
        e.department,
        e.role,
        e.joiningDate,
        AVG(r.rating)
    )
    FROM Employee e
    LEFT JOIN e.reviews r
    WHERE (:department IS NULL OR e.department = :department)
    GROUP BY e.id
    HAVING (:minRating IS NULL OR AVG(r.rating) >= :minRating)
    """)
    List<EmployeeResponseDto> filterEmployees(String department, Double minRating);
}
