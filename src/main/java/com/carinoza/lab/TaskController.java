package com.carinoza.lab;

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
    private final AtomicLong idCounter = new AtomicLong(1);

    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task taskRequest) {
        if (taskRequest.getName() == null || taskRequest.getName().isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        Task newTask = new Task(idCounter.getAndIncrement(), taskRequest.getName());
        tasks.add(newTask);
        return new ResponseEntity<>(newTask, HttpStatus.CREATED);
    }

    @GetMapping
    public List<Task> listTasks() {
        return tasks;
    }
}
