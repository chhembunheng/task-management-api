package com.example.task_api.Dto;

public record ApiResponse<T> (
    String message,
    T data
) {
}