package com.carinoza.lab.task;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {

    private final List<Task> tasks = Collections.synchronizedList(new ArrayList<>());
    private final AtomicLong idCounter = new AtomicLong(1);

    public Task createTask(String title, String description) {
        Task task = new Task(idCounter.getAndIncrement(), title, description);
        tasks.add(task);
        return task;
    }

    public List<Task> listTasks() {
        synchronized (tasks) {
            return new ArrayList<>(tasks); // return a copy
        }
    }
}
