package com.project.EmployeePerformanceTracker.dto;

import java.time.LocalDateTime;

public class ReviewResponseDto {
    private Long id;
    private Integer rating;
    private String reviewerNotes;
    private LocalDateTime submittedAt;
    private Long employeeId;
    private String employeeName;
    private Long cycleId;
    private String cycleName;

    public ReviewResponseDto(Long id, Integer rating, String reviewerNotes,
                             LocalDateTime submittedAt,
                             Long employeeId, String employeeName,
                             Long cycleId, String cycleName) {
        this.id = id;
        this.rating = rating;
        this.reviewerNotes = reviewerNotes;
        this.submittedAt = submittedAt;
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.cycleId = cycleId;
        this.cycleName = cycleName;
    }

    public Long getId() {
        return id;
    }

    public Integer getRating() {
        return rating;
    }

    public String getReviewerNotes() {
        return reviewerNotes;
    }

    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public Long getCycleId() {
        return cycleId;
    }

    public String getCycleName() {
        return cycleName;
    }
}
