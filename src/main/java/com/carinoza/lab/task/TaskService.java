package com.carinoza.lab.task;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {

    private final List<Task> tasks = Collections.synchronizedList(new ArrayList<>());
    private final AtomicLong idCounter = new AtomicLong(0);

    public Task createTask(String description) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description must not be empty");
        }
        Task task = new Task(idCounter.incrementAndGet(), description);
        tasks.add(task);
        return task;
    }

    public List<Task> getAllTasks() {
        synchronized (tasks) {
            return new ArrayList<>(tasks);
        }
    }
}