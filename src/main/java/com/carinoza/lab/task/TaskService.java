package com.carinoza.lab.task;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

@Service
public class TaskService {

    private final List<Task> tasks = Collections.synchronizedList(new ArrayList<>());
    private final AtomicLong idGenerator = new AtomicLong();

    public Task createTask(String description) {
        Long id = idGenerator.incrementAndGet();
        Task task = new Task(id, description);
        tasks.add(task);
        return task;
    }

    public List<Task> getAllTasks() {
        synchronized(tasks) {
            return new ArrayList<>(tasks);
        }
    }
}
