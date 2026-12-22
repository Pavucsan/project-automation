package com.carinoza.lab.task;

import static org.assertj.core.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TaskServiceTest {

    private TaskService taskService;

    @BeforeEach
    void setUp() {
        taskService = new TaskService();
    }

    @Test
    void createTask_shouldAddTaskWithUniqueId() {
        Task t1 = taskService.createTask("Task 1");
        Task t2 = taskService.createTask("Task 2");

        assertThat(t1.getId()).isNotNull();
        assertThat(t2.getId()).isNotNull();
        assertThat(t1.getId()).isNotEqualTo(t2.getId());

        assertThat(t1.getDescription()).isEqualTo("Task 1");
        assertThat(t2.getDescription()).isEqualTo("Task 2");
    }

    @Test
    void getAllTasks_shouldReturnAllCreatedTasks() {
        taskService.createTask("Task A");
        taskService.createTask("Task B");

        List<Task> tasks = taskService.getAllTasks();

        assertThat(tasks).hasSize(2)
                .extracting(Task::getDescription)
                .containsExactly("Task A", "Task B");
    }

    @Test
    void getAllTasks_shouldReturnCopyNotAffectingOriginalList() {
        taskService.createTask("Task X");
        List<Task> tasks = taskService.getAllTasks();
        tasks.clear();
        List<Task> tasksAfterClear = taskService.getAllTasks();
        assertThat(tasksAfterClear).isNotEmpty();
    }
}
