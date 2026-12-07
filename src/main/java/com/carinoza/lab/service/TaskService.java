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
    private final AtomicLong idCounter = new AtomicLong(1);

    public Task createTask(Task task) {
        long id = idCounter.getAndIncrement();
        Task newTask = new Task(id, task.getDescription());
        tasks.add(newTask);
        return newTask;
    }

    public List<Task> listTasks() {
        synchronized (tasks) {
            return new ArrayList<>(tasks);
        }
    }
}
