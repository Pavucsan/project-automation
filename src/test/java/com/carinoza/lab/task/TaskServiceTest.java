package com.carinoza.lab.task;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

class TaskServiceTest {

    private TaskService taskService;

    @BeforeEach
    void setUp() {
        taskService = new TaskService();
    }

    @Test
    void createTask_shouldAssignIdAndStoreTask() {
        Task t = new Task(null, "Test Task", "Test Description");
        Task saved = taskService.createTask(t);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getTitle()).isEqualTo(t.getTitle());
        assertThat(saved.getDescription()).isEqualTo(t.getDescription());
    }

    @Test
    void getAllTasks_shouldReturnCreatedTasks() {
        Task t1 = new Task(null, "title1", "desc1");
        Task t2 = new Task(null, "title2", "desc2");
        taskService.createTask(t1);
        taskService.createTask(t2);

        List<Task> tasks = taskService.getAllTasks();
        assertThat(tasks).hasSize(2);
        assertThat(tasks).extracting(Task::getTitle).containsExactly("title1", "title2");
    }
}