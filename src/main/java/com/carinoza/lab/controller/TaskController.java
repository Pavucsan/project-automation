package com.carinoza.lab.controller;

import com.carinoza.lab.model.Task;
import com.carinoza.lab.model.TaskCreateRequest;
import com.carinoza.lab.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public Task createTask(@RequestBody TaskCreateRequest request) {
        return taskService.create(request.getTitle(), request.getDescription());
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Task> listTasks() {
        return taskService.list();
    }
}
