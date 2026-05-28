package com.project_1.student_task_manager.controller;


import com.project_1.student_task_manager.model.Task;
import com.project_1.student_task_manager.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@CrossOrigin(origins = "*")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public List<Task> getTasks() {
        return taskService.getTasks();
    }

    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return taskService.createTask(task);
    }

    @PutMapping("/{id}")
    public String completeTask(@PathVariable Integer id) {
        return taskService.completeTask(id);
    }

    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Integer id) {
        return taskService.deleteTask(id);
    }
}