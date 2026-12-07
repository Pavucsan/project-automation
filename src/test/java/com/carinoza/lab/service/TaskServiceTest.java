package com.carinoza.lab.service;

import com.carinoza.lab.model.Task;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class TaskServiceTest {

    private TaskService taskService;

    @BeforeEach
    void setup() {
        taskService = new TaskService();
    }

    @Test
    void createTask_shouldAssignIdAndStore() {
        Task task = new Task(null, "Test task");
        Task created = taskService.createTask(task);

        assertThat(created.getId()).isNotNull();
        assertThat(created.getDescription()).isEqualTo("Test task");

        List<Task> tasks = taskService.listTasks();
        assertThat(tasks).contains(created);
    }

    @Test
    void listTasks_shouldReturnAllCreatedTasks() {
        Task t1 = taskService.createTask(new Task(null, "Task 1"));
        Task t2 = taskService.createTask(new Task(null, "Task 2"));

        List<Task> tasks = taskService.listTasks();

        assertThat(tasks).hasSize(2).contains(t1, t2);
    }
}
