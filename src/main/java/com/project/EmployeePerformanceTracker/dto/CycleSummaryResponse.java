package com.project.EmployeePerformanceTracker.dto;

public class CycleSummaryResponse {
    private double averageRating;
    private Long topPerformer;
    private long completedGoals;
    private long missedGoals;

    public CycleSummaryResponse(double averageRating,
                                Long topPerformer,
                                long completedGoals,
                                long missedGoals) {
        this.averageRating = averageRating;
        this.topPerformer = topPerformer;
        this.completedGoals = completedGoals;
        this.missedGoals = missedGoals;
    }

    public double getAverageRating() {
        return averageRating;
    }

    public Long getTopPerformer() {
        return topPerformer;
    }

    public long getCompletedGoals() {
        return completedGoals;
    }

    public long getMissedGoals() {
        return missedGoals;
    }
}
