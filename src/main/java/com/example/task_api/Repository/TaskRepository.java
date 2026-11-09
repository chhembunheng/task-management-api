package com.example.task_api.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.task_api.Model.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

}
