package com.project.EmployeePerformanceTracker.repository;

import com.project.EmployeePerformanceTracker.entity.Goal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface GoalRepository extends JpaRepository<Goal, Long> {

    List<Goal> findByCycleId(Long cycleId);

    List<Goal> findByEmployeeId(Long employeeId);

    @Query("SELECT g.status, COUNT(g) FROM Goal g WHERE g.cycle.id = :cycleId GROUP BY g.status")
    List<Object[]> countGoalsByStatus(Long cycleId);
}
