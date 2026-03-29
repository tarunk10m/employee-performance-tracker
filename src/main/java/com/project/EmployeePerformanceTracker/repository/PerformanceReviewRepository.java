package com.project.EmployeePerformanceTracker.repository;

import com.project.EmployeePerformanceTracker.dto.ReviewResponseDto;
import com.project.EmployeePerformanceTracker.entity.PerformanceReview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PerformanceReviewRepository extends JpaRepository<PerformanceReview, Long> {
    List<PerformanceReview> findByEmployeeId(Long employeeId);

    List<PerformanceReview> findByCycleId(Long cycleId);

    @Query("SELECT AVG(r.rating) FROM PerformanceReview r WHERE r.cycle.id = :cycleId")
    Double findAverageRatingByCycle(Long cycleId);

    @Query("SELECT r.employee.id FROM PerformanceReview r WHERE r.cycle.id = :cycleId ORDER BY r.rating DESC")
    List<Long> findTopPerformers(Long cycleId);

    @Query("""
            SELECT new com.project.EmployeePerformanceTracker.dto.ReviewResponseDto(
                r.id,
                r.rating,
                r.reviewerNotes,
                r.submittedAt,
                r.employee.id,
                r.employee.name,
                r.cycle.id,
                r.cycle.name
            )
            FROM PerformanceReview r
            WHERE r.employee.id = :employeeId
            """)
    List<ReviewResponseDto> findReviewDtosByEmployeeId(Long employeeId);
}