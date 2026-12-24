package com.carinoza.lab.task;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TaskServiceTest {

    private TaskService taskService;

    @BeforeEach
    void setUp() {
        taskService = new TaskService();
    }

    @Test
    void createTask_and_getAllTasks() {
        Task task1 = taskService.createTask("First task");
        Task task2 = taskService.createTask("Second task");

        assertThat(task1.getId()).isNotNull();
        assertThat(task1.getDescription()).isEqualTo("First task");

        assertThat(task2.getId()).isGreaterThan(task1.getId());
        assertThat(task2.getDescription()).isEqualTo("Second task");

        List<Task> allTasks = taskService.getAllTasks();
        assertThat(allTasks).containsExactly(task1, task2);
    }

    @Test
    void createTask_withEmptyDescription_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> taskService.createTask(null));
        assertThrows(IllegalArgumentException.class, () -> taskService.createTask(""));
        assertThrows(IllegalArgumentException.class, () -> taskService.createTask("  "));
    }
}