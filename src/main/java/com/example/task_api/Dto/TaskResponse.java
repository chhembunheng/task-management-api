package com.example.task_api.Dto;

import java.time.LocalDateTime;

import com.example.task_api.Model.Task;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class TaskResponse {

    private final Long id;
    private final String title;
    private final String description;
    private final String status;
    private final LocalDateTime createdAt;
    private final LocalDateTime dueDate;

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