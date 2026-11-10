package com.example.task_api.Dto;

import java.time.LocalDateTime;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UpdateTaskRequest (
    @Size(max = 100) @Pattern(regexp = "^[a-zA-Z0-9\\s]+$", message = "Title can only contain letters, numbers, and spaces") String title,
    @Size(max = 255, message = "Description can only contain up to 255 characters") String description,
    @Size(max = 50, message = "Status can only contain up to 50 characters") String status,
    LocalDateTime dueDate
) {
}