package com.carinoza.lab.task;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task taskRequest) {
        if (taskRequest.getDescription() == null || taskRequest.getDescription().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        Task created = taskService.createTask(taskRequest.getDescription());
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping
    public List<Task> listTasks() {
        return taskService.getAllTasks();
    }
}