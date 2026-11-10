package com.example.task_api.Dto;

import java.time.LocalDateTime;

public record UpdateTaskRequest (
    String title,
    String description,
    String status,
    LocalDateTime dueDate
) {
}