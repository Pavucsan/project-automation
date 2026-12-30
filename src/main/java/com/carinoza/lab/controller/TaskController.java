package com.carinoza.lab.controller;

import com.carinoza.lab.model.Task;
import com.carinoza.lab.model.TaskRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final List<Task> tasks = new CopyOnWriteArrayList<>();
    private final AtomicLong idCounter = new AtomicLong();

    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody TaskRequest taskRequest) {
        if (taskRequest.title() == null || taskRequest.title().isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        Task newTask = new Task(idCounter.incrementAndGet(), taskRequest.title(), taskRequest.description());
        tasks.add(newTask);
        return new ResponseEntity<>(newTask, HttpStatus.CREATED);
    }

    @GetMapping
    public List<Task> listTasks() {
        return tasks;
    }
}
