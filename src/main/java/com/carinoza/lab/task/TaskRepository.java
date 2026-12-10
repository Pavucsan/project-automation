package com.carinoza.lab.task;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

@Repository
public class TaskRepository {

    private final List<Task> tasks = Collections.synchronizedList(new ArrayList<>());
    private final AtomicLong idGenerator = new AtomicLong(0);

    public Task save(Task task) {
        Long id = idGenerator.incrementAndGet();
        task.setId(id);
        tasks.add(task);
        return task;
    }

    public List<Task> findAll() {
        synchronized (tasks) {
            return new ArrayList<>(tasks);
        }
    }
}
