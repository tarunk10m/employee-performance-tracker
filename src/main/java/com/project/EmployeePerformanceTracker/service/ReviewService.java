package com.project.EmployeePerformanceTracker.service;

import com.project.EmployeePerformanceTracker.dto.ReviewRequestDto;
import com.project.EmployeePerformanceTracker.dto.ReviewResponseDto;
import com.project.EmployeePerformanceTracker.entity.Employee;
import com.project.EmployeePerformanceTracker.entity.PerformanceReview;
import com.project.EmployeePerformanceTracker.entity.ReviewCycle;
import com.project.EmployeePerformanceTracker.repository.EmployeeRepository;
import com.project.EmployeePerformanceTracker.repository.PerformanceReviewRepository;
import com.project.EmployeePerformanceTracker.repository.ReviewCycleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {


    private final PerformanceReviewRepository reviewRepository;
    private final EmployeeRepository employeeRepository;
    private final ReviewCycleRepository cycleRepository;

    public ReviewService(PerformanceReviewRepository reviewRepository,
                         EmployeeRepository employeeRepository,
                         ReviewCycleRepository cycleRepository) {
        this.reviewRepository = reviewRepository;
        this.employeeRepository = employeeRepository;
        this.cycleRepository = cycleRepository;
    }

    public ReviewResponseDto submitReview(ReviewRequestDto dto) {
        Employee employee = employeeRepository.findById(dto.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        ReviewCycle cycle = cycleRepository.findById(dto.getCycleId())
                .orElseThrow(() -> new RuntimeException("Review cycle not found"));

        PerformanceReview review = new PerformanceReview();
        review.setEmployee(employee);
        review.setCycle(cycle);
        review.setRating(dto.getRating());
        review.setReviewerNotes(dto.getReviewerNotes());
        review.setSubmittedAt(dto.getSubmittedAt());

        PerformanceReview saved = reviewRepository.save(review);

        return new ReviewResponseDto(
                saved.getId(),
                saved.getRating(),
                saved.getReviewerNotes(),
                saved.getSubmittedAt(),
                employee.getId(),
                employee.getName(),
                cycle.getId(),
                cycle.getName()
        );
    }

    public List<ReviewResponseDto> getEmployeeReviews(Long employeeId) {
        return reviewRepository.findReviewDtosByEmployeeId(employeeId);
    }

}
