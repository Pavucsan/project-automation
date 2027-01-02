package com.carinoza.lab.task;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {

    private final List<Task> tasks = Collections.synchronizedList(new ArrayList<>());
    private final AtomicLong counter = new AtomicLong(1);

    public Task createTask(String description) {
        Task task = new Task(counter.getAndIncrement(), description);
        tasks.add(task);
        return task;
    }

    public List<Task> getAllTasks() {
        synchronized (tasks) {
            return new ArrayList<>(tasks);
        }
    }
}