package com.project_1.student_task_manager.repository;

import com.project_1.student_task_manager.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Integer> {
}