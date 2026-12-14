package com.carinoza.lab.task;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.List;

import static org.mockito.Mockito.*;

@WebMvcTest(TaskController.class)
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TaskService taskService;

    @Autowired
    private ObjectMapper objectMapper;

    private Task sampleTask1;
    private Task sampleTask2;

    @BeforeEach
    void setup() {
        sampleTask1 = new Task(1L, "Test Task 1", "Description 1");
        sampleTask2 = new Task(2L, "Test Task 2", "Description 2");
    }

    @Test
    void createTaskShouldReturnCreatedTask() throws Exception {
        Task input = new Task(null, "New Task", "New Description");
        Task returnedTask = new Task(1L, "New Task", "New Description");

        when(taskService.createTask(input.getTitle(), input.getDescription())).thenReturn(returnedTask);

        MvcResult result = mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(input)))
            .andExpect(status().isCreated())
            .andReturn();

        String responseContent = result.getResponse().getContentAsString();
        Task actual = objectMapper.readValue(responseContent, Task.class);

        assertThat(actual.getId()).isEqualTo(1L);
        assertThat(actual.getTitle()).isEqualTo(input.getTitle());
        assertThat(actual.getDescription()).isEqualTo(input.getDescription());
    }

    @Test
    void createTaskWithBlankTitleShouldReturnBadRequest() throws Exception {
        Task input = new Task(null, "", "Desc");

        mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(input)))
               .andExpect(status().isBadRequest());
    }

    @Test
    void listTasksReturnsAllTasks() throws Exception {
        List<Task> allTasks = List.of(sampleTask1, sampleTask2);
        when(taskService.listTasks()).thenReturn(allTasks);

        MvcResult result = mockMvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andReturn();

        String response = result.getResponse().getContentAsString();
        Task[] returnedTasks = objectMapper.readValue(response, Task[].class);

        assertThat(returnedTasks).hasSize(2);
        assertThat(returnedTasks[0].getTitle()).isEqualTo(sampleTask1.getTitle());
        assertThat(returnedTasks[1].getTitle()).isEqualTo(sampleTask2.getTitle());
    }
}