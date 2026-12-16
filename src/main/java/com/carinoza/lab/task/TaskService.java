package com.carinoza.lab.task;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Service;

@Service
public class TaskService {
    private final List<Task> tasks = Collections.synchronizedList(new ArrayList<>());
    private final AtomicLong nextId = new AtomicLong();

    public Task createTask(String description) {
        Task task = new Task(nextId.incrementAndGet(), description);
        tasks.add(task);
        return task;
    }

    public List<Task> getAllTasks() {
        synchronized (tasks) {
            return new ArrayList<>(tasks);
        }
    }
}
