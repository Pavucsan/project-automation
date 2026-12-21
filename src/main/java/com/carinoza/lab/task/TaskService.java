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

    public Task createTask(Task task) {
        Long id = counter.getAndIncrement();
        Task toSave = new Task(id, task.getTitle(), task.getDescription());
        tasks.add(toSave);
        return toSave;
    }

    public List<Task> getAllTasks() {
        synchronized (tasks) {
            return new ArrayList<>(tasks);
        }
    }
}