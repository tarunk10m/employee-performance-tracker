package com.project.EmployeePerformanceTracker.controller;

import com.project.EmployeePerformanceTracker.dto.ApiResponse;
import com.project.EmployeePerformanceTracker.dto.CycleSummaryResponse;
import com.project.EmployeePerformanceTracker.dto.ErrorDto;
import com.project.EmployeePerformanceTracker.service.CycleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/cycles")
public class CycleController {

    private final CycleService cycleService;

    public CycleController(CycleService cycleService) {
        this.cycleService = cycleService;
    }

@GetMapping("/{id}/summary")
public ResponseEntity<ApiResponse<CycleSummaryResponse>> getSummary(
        @PathVariable Long id) {
    try {
        CycleSummaryResponse summary = cycleService.getCycleSummary(id);
        return ResponseEntity.ok(ApiResponse.success(summary));
    } catch (Exception e) {
        List<ErrorDto> errors = List.of(new ErrorDto("CYCLE_SUMMARY_ERROR", e.getMessage()));
        return ResponseEntity.status(500).body(ApiResponse.failure(errors));
    }
}
}
