package com.carinoza.lab.controller;

import com.carinoza.lab.model.Task;
import com.carinoza.lab.service.TaskService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.assertj.core.api.Assertions.assertThat;

@WebMvcTest(TaskController.class)
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TaskService taskService;

    @Autowired
    private ObjectMapper objectMapper;

    private Task task1;

    @BeforeEach
    void setup() {
        task1 = new Task(1L, "Test Task");
    }

    @Test
    void createTask_whenValid_returnsCreatedTask() throws Exception {
        when(taskService.createTask(any(Task.class))).thenReturn(task1);

        String jsonRequest = objectMapper.writeValueAsString(new Task(null, "Test Task"));

        var mvcResult = mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonRequest))
                .andExpect(status().isCreated())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andReturn();

        String responseJson = mvcResult.getResponse().getContentAsString();
        Task responseTask = objectMapper.readValue(responseJson, Task.class);
        assertThat(responseTask.getId()).isEqualTo(1L);
        assertThat(responseTask.getDescription()).isEqualTo("Test Task");
    }

    @Test
    void listTasks_shouldReturnAllTasks() throws Exception {
        List<Task> taskList = List.of(
                new Task(1L, "Task 1"),
                new Task(2L, "Task 2")
        );

        when(taskService.listTasks()).thenReturn(taskList);

        mockMvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(mvcResult -> {
                    String jsonResponse = mvcResult.getResponse().getContentAsString();
                    Task[] tasks = objectMapper.readValue(jsonResponse, Task[].class);
                    assertThat(tasks).hasSize(2);
                    assertThat(tasks[0].getDescription()).isEqualTo("Task 1");
                    assertThat(tasks[1].getDescription()).isEqualTo("Task 2");
                });
    }
}
