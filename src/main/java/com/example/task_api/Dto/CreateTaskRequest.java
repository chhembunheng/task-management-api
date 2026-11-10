package com.example.task_api.Dto;

import java.time.LocalDateTime;

public record CreateTaskRequest(
    String title,
    String description,
    LocalDateTime dueDate
) {
}