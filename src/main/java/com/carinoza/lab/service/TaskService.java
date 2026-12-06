package com.carinoza.lab.service;

import com.carinoza.lab.model.Task;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {
    private final List<Task> tasks = Collections.synchronizedList(new ArrayList<>());
    private final AtomicLong idGenerator = new AtomicLong(1);

    public Task create(String title, String description) {
        long id = idGenerator.getAndIncrement();
        Task task = new Task(id, title, description);
        tasks.add(task);
        return task;
    }

    public List<Task> list() {
        synchronized (tasks) {
            return new ArrayList<>(tasks);
        }
    }
}
