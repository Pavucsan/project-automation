package com.carinoza.lab.task;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

@Service
public class TaskService {
    private final Map<Long, Task> tasks = Collections.synchronizedMap(new LinkedHashMap<>());
    private final AtomicLong idGenerator = new AtomicLong(1);

    public Task createTask(Task task) {
        long id = idGenerator.getAndIncrement();
        Task newTask = new Task(id, task.getDescription());
        tasks.put(id, newTask);
        return newTask;
    }

    public List<Task> listTasks() {
        synchronized(tasks) {
            return tasks.values().stream().collect(Collectors.toList());
        }
    }
}
