package com.carinoza.lab.task;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {
    private final List<Task> tasks = Collections.synchronizedList(new ArrayList<>());
    private final AtomicLong idGenerator = new AtomicLong(0);

    public Task createTask(Task task) {
        long id = idGenerator.incrementAndGet();
        Task newTask = new Task(id, task.getTitle(), task.getDescription());
        tasks.add(newTask);
        return newTask;
    }

    public List<Task> listTasks() {
        synchronized (tasks) {
            return new ArrayList<>(tasks);
        }
    }
}