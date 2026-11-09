
package com.example.task_api.Service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.task_api.Model.Task;
import com.example.task_api.Repository.TaskRepository;

@Service
@Transactional(readOnly = true)
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

	@Transactional
	public Task createTask(Task task) {
		try {
			return taskRepository.save(task);
		} catch (DataAccessException ex) {
			throw new ResponseStatusException(
				HttpStatus.INTERNAL_SERVER_ERROR,
				"Failed to create task",
				ex
			);
		}
	}

    public Task getTaskById(Long id) {
        try {
			return taskRepository.findById(id)
					.orElseThrow(() -> new ResponseStatusException(
							HttpStatus.NOT_FOUND,
							"Task not found with id: " + id
					));
		} catch (DataAccessException ex) {
			throw new ResponseStatusException(
					HttpStatus.INTERNAL_SERVER_ERROR,
					"Failed to retrieve task",
					ex
			);
		}
    }

    @Transactional
    public Task updateTask(Long id, Task updatedTask) {
        try {
			Task existingTask = getTaskById(id);
			if (updatedTask.getTitle() != null) {
				existingTask.setTitle(updatedTask.getTitle());
			}
			if (updatedTask.getDescription() != null) {
				existingTask.setDescription(updatedTask.getDescription());
			}
			if (updatedTask.getStatus() != null) {
				existingTask.setStatus(updatedTask.getStatus());
			}
			if (updatedTask.getDueDate() != null) {
				existingTask.setDueDate(updatedTask.getDueDate());
			}

			return taskRepository.save(existingTask);
		} catch (DataAccessException ex) {
			throw new ResponseStatusException(
					HttpStatus.INTERNAL_SERVER_ERROR,
					"Failed to update task",
					ex
			);
		}
    }

    @Transactional
    public void deleteTask(Long id) {
        try {
			Task task = getTaskById(id);
			taskRepository.delete(task);
		} catch (DataAccessException ex) {
			throw new ResponseStatusException(
					HttpStatus.INTERNAL_SERVER_ERROR,
					"Failed to delete task",
					ex
			);
		}
    }
}
