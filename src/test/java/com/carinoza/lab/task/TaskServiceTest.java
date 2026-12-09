package com.carinoza.lab.task;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TaskServiceTest {

    private TaskService taskService;

    @BeforeEach
    void setup() {
        taskService = new TaskService();
    }

    @Test
    void createTaskAssignsIdAndStores() {
        Task task = new Task(null, "Test task");
        Task created = taskService.createTask(task);

        assertThat(created.getId()).isNotNull();
        assertThat(created.getDescription()).isEqualTo("Test task");

        List<Task> allTasks = taskService.listTasks();
        assertThat(allTasks).contains(created);
    }

    @Test
    void listTasksReturnsAllCreatedInOrder() {
        Task task1 = new Task(null, "Task 1");
        Task task2 = new Task(null, "Task 2");

        Task created1 = taskService.createTask(task1);
        Task created2 = taskService.createTask(task2);

        List<Task> tasks = taskService.listTasks();

        assertThat(tasks).hasSize(2).containsExactly(created1, created2);
    }
}
