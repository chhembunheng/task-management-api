package com.example.task_api.Dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;

public record CreateTaskRequest(
    @NotBlank @Size(max = 100) @Pattern(regexp = "^[a-zA-Z0-9\\s]+$", message = "Title can only contain letters, numbers, and spaces") String title,
    @Size(max = 255, message = "Description can only contain up to 255 characters") String description,
    LocalDateTime dueDate
) {
}