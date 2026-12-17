package com.carinoza.lab.task;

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
    void createTask_and_listTasks() {
        Task task1 = taskService.createTask("Title 1", "Desc 1");
        Task task2 = taskService.createTask("Title 2", "Desc 2");

        assertThat(task1.getId()).isNotNull();
        assertThat(task1.getTitle()).isEqualTo("Title 1");
        assertThat(task1.getDescription()).isEqualTo("Desc 1");

        assertThat(task2.getId()).isNotNull();
        assertThat(task2.getTitle()).isEqualTo("Title 2");
        assertThat(task2.getDescription()).isEqualTo("Desc 2");

        List<Task> tasks = taskService.listTasks();
        assertThat(tasks).hasSize(2).containsExactly(task1, task2);
    }

    @Test
    void listTasks_returns_copy() {
        taskService.createTask("Title 1", "Desc 1");
        List<Task> firstList = taskService.listTasks();
        List<Task> secondList = taskService.listTasks();

        // Verify lists are different instances
        assertThat(firstList).isNotSameAs(secondList);

        // Modify returned list does not affect stored
        firstList.clear();

        List<Task> thirdList = taskService.listTasks();
        assertThat(thirdList).isNotEmpty();
    }
}
