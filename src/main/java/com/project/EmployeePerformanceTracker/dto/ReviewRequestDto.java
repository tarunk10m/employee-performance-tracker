package com.project.EmployeePerformanceTracker.dto;
import java.time.LocalDateTime;
public class ReviewRequestDto {
    private Long employeeId;
    private Long cycleId;
    private Integer rating;
    private String reviewerNotes;
    private LocalDateTime submittedAt;

    public Long getEmployeeId() {
        return employeeId;
    }

    public Long getCycleId() {
        return cycleId;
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
}
