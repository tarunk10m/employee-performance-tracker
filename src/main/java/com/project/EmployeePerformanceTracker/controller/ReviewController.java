package com.project.EmployeePerformanceTracker.controller;

import com.project.EmployeePerformanceTracker.dto.ApiResponse;
import com.project.EmployeePerformanceTracker.dto.ErrorDto;
import com.project.EmployeePerformanceTracker.dto.ReviewRequestDto;
import com.project.EmployeePerformanceTracker.dto.ReviewResponseDto;
import com.project.EmployeePerformanceTracker.entity.PerformanceReview;
import com.project.EmployeePerformanceTracker.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

@PostMapping("/reviews")
public ResponseEntity<ApiResponse<ReviewResponseDto>> submitReview(
        @RequestBody ReviewRequestDto dto) {
    try {
        ReviewResponseDto response = reviewService.submitReview(dto);
        return ResponseEntity.ok(ApiResponse.success(response));
    } catch (Exception e) {
        List<ErrorDto> errors = List.of(new ErrorDto("REVIEW_SUBMIT_ERROR", e.getMessage()));
        return ResponseEntity.status(500).body(ApiResponse.failure(errors));
    }
}
    @GetMapping("/employees/{id}/reviews")
    public ResponseEntity<ApiResponse<List<ReviewResponseDto>>> getEmployeeReviews(
            @PathVariable Long id) {
        try {
            List<ReviewResponseDto> reviews = reviewService.getEmployeeReviews(id);
            return ResponseEntity.ok(ApiResponse.success(reviews));
        } catch (Exception e) {
            List<ErrorDto> errors = List.of(new ErrorDto("REVIEW_FETCH_ERROR", e.getMessage()));
            return ResponseEntity.status(500).body(ApiResponse.failure(errors));
        }
    }
}
