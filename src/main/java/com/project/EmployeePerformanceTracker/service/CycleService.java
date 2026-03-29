package com.project.EmployeePerformanceTracker.service;

import com.project.EmployeePerformanceTracker.dto.CycleSummaryResponse;
import com.project.EmployeePerformanceTracker.repository.GoalRepository;
import com.project.EmployeePerformanceTracker.repository.PerformanceReviewRepository;
import org.springframework.stereotype.Service;

@Service
public class CycleService {

    private final PerformanceReviewRepository reviewRepository;
    private final GoalRepository goalRepository;

    public CycleService(PerformanceReviewRepository reviewRepository,
                        GoalRepository goalRepository) {
        this.reviewRepository = reviewRepository;
        this.goalRepository = goalRepository;
    }

    public CycleSummaryResponse getCycleSummary(Long cycleId) {

        Double avg = reviewRepository.findAverageRatingByCycle(cycleId);
        Long topPerformer = reviewRepository.findTopPerformers(cycleId)
                .stream()
                .findFirst()
                .orElse(null);

        long completed = 0;
        long missed = 0;

        for (Object[] row : goalRepository.countGoalsByStatus(cycleId)) {
            String status = (String) row[0];
            Long count = (Long) row[1];

            if ("completed".equalsIgnoreCase(status)) completed = count;
            if ("missed".equalsIgnoreCase(status)) missed = count;
        }

        return new CycleSummaryResponse(
                avg != null ? avg : 0,
                topPerformer,
                completed,
                missed
        );
    }
}
