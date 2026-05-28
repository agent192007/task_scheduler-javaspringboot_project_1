package com.project_1.student_task_manager.service;

import com.project_1.student_task_manager.model.Task;
import com.project_1.student_task_manager.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getTasks() {
        return taskRepository.findAll();
    }

    public Task createTask(Task task) {

        task.setCompleted(false);

        return taskRepository.save(task);
    }

    public String completeTask(Integer id) {

        Task task = taskRepository.findById(id).orElse(null);

        if (task == null) {
            return "Task not found";
        }

        task.setCompleted(true);

        taskRepository.save(task);

        return "Task completed";
    }

    public String deleteTask(Integer id) {

        taskRepository.deleteById(id);

        return "Task deleted";
    }
}