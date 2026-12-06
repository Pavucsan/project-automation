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
    void create_shouldAddTaskWithIncrementingId() {
        Task task1 = taskService.create("Title 1", "Description 1");
        Task task2 = taskService.create("Title 2", "Description 2");

        assertThat(task1.getId()).isEqualTo(1L);
        assertThat(task1.getTitle()).isEqualTo("Title 1");
        assertThat(task1.getDescription()).isEqualTo("Description 1");

        assertThat(task2.getId()).isEqualTo(2L);
        assertThat(task2.getTitle()).isEqualTo("Title 2");
        assertThat(task2.getDescription()).isEqualTo("Description 2");
    }

    @Test
    void list_shouldReturnAllCreatedTasksInOrder() {
        Task task1 = taskService.create("Title 1", "Description 1");
        Task task2 = taskService.create("Title 2", "Description 2");
        List<Task> tasks = taskService.list();

        assertThat(tasks).hasSize(2).containsExactly(task1, task2);
    }

    @Test
    void list_shouldReturnSnapshotOfTasks() {
        taskService.create("Title 1", "Description 1");
        List<Task> before = taskService.list();
        assertThat(before).hasSize(1);

        taskService.create("Title 2", "Description 2");
        // The previously returned list should not include the new task - this verifies defensive copy
        assertThat(before).hasSize(1);

        List<Task> after = taskService.list();
        assertThat(after).hasSize(2);
    }
}
