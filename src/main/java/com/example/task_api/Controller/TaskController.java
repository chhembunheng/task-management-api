package com.example.task_api.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.task_api.Dto.CreateTaskRequest;
import com.example.task_api.Dto.TaskResponse;
import com.example.task_api.Dto.UpdateTaskRequest;
import com.example.task_api.Dto.ApiResponse;
import com.example.task_api.Service.TaskService;
import org.springframework.context.MessageSource;
import jakarta.validation.Valid;
import java.util.Locale;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;
    private final MessageSource messageSource;

    public TaskController(TaskService taskService, MessageSource messageSource) {
        this.taskService = taskService;
        this.messageSource = messageSource;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<TaskResponse>>> getAllTasks(Locale locale) {
        return ResponseEntity.ok(new ApiResponse<>(messageSource.getMessage("task.retrieved.successfully", null, locale), taskService.getAllTasks()));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<TaskResponse>> createTask(@Valid @RequestBody CreateTaskRequest request, Locale locale) {

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(new ApiResponse<>(messageSource.getMessage("task.created.successfully", null, locale), taskService.createTask(request)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TaskResponse>> getTaskById(
            @PathVariable Long id,
            Locale locale) {

        return ResponseEntity.ok(new ApiResponse<>(messageSource.getMessage("task.retrieved.successfully", null, locale), taskService.getTaskById(id)));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<TaskResponse>> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody UpdateTaskRequest request,
            Locale locale) {

        return ResponseEntity.ok(new ApiResponse<>(messageSource.getMessage("task.updated.successfully", null, locale), taskService.updateTask(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteTask(@PathVariable Long id, Locale locale) {
        taskService.deleteTask(id);

        return ResponseEntity.ok(new ApiResponse<>(messageSource.getMessage("task.deleted.successfully", null, locale), null));
    }
}