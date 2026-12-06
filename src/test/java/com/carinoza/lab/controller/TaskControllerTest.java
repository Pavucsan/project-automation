package com.carinoza.lab.controller;

import com.carinoza.lab.model.Task;
import com.carinoza.lab.model.TaskCreateRequest;
import com.carinoza.lab.service.TaskService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TaskController.class)
class TaskControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TaskService taskService;

    private Task exampleTask;

    @BeforeEach
    void setup() {
        exampleTask = new Task(1L, "Test Task", "Test Description");
    }

    @Test
    void createTask_createsAndReturnsTask() throws Exception {
        given(taskService.create(anyString(), anyString())).willReturn(exampleTask);

        String requestJson = "{\"title\":\"Test Task\",\"description\":\"Test Description\"}";

        mockMvc.perform(post("/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.title", is("Test Task")))
                .andExpect(jsonPath("$.description", is("Test Description")));

        verify(taskService).create("Test Task", "Test Description");
    }

    @Test
    void listTasks_returnsListOfTasks() throws Exception {
        List<Task> tasks = List.of(
                new Task(1L, "Task 1", "Desc 1"),
                new Task(2L, "Task 2", "Desc 2")
        );
        given(taskService.list()).willReturn(tasks);

        mockMvc.perform(get("/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()", is(2)))
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].title", is("Task 1")))
                .andExpect(jsonPath("$[0].description", is("Desc 1")))
                .andExpect(jsonPath("$[1].id", is(2)))
                .andExpect(jsonPath("$[1].title", is("Task 2")))
                .andExpect(jsonPath("$[1].description", is("Desc 2")));
    }
}
