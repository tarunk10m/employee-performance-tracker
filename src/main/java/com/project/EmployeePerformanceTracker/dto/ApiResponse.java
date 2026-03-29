package com.project.EmployeePerformanceTracker.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {
    private String status;
    private T data;
    private List<ErrorDto> errors;

    public ApiResponse() {}

    public ApiResponse(String status, T data, List<ErrorDto> errors) {
        this.status = status;
        this.data = data;
        this.errors = errors;
    }

    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>("SUCCEEDED", data, null);
    }

    public static <T> ApiResponse<T> failure(List<ErrorDto> errors) {
        return new ApiResponse<>("FAILED", null, errors);
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public List<ErrorDto> getErrors() {
        return errors;
    }

    public void setErrors(List<ErrorDto> errors) {
        this.errors = errors;
    }
}
