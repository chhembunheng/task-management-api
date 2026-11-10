package com.example.task_api.Dto;

import java.time.LocalDateTime;

import com.example.task_api.Model.Task;

public record TaskResponse(
    Long id,
    String title,
    String description,
    String status,
    LocalDateTime createdAt,
    LocalDateTime dueDate
) {

    public static TaskResponse from(Task task) {
        return new TaskResponse(
            task.getId(),
            task.getTitle(),
            task.getDescription(),
            task.getStatus(),
            task.getCreatedAt(),
            task.getDueDate()
        );
    }
}