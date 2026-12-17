package com.carinoza.lab.task;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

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
        sampleTask1 = new Task(1L, "Task One", "Description 1");
        sampleTask2 = new Task(2L, "Task Two", "Description 2");
    }

    @Test
    void testCreateTask_valid() throws Exception {
        TaskController.TaskCreateRequest request = new TaskController.TaskCreateRequest();
        request.setTitle("New Task");
        request.setDescription("New Desc");

        Task createdTask = new Task(5L, "New Task", "New Desc");
        given(taskService.createTask(anyString(), anyString())).willReturn(createdTask);

        mockMvc.perform(post("/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", is(5)))
                .andExpect(jsonPath("$.title", is("New Task")))
                .andExpect(jsonPath("$.description", is("New Desc")));

        then(taskService).should().createTask(eq("New Task"), eq("New Desc"));
    }

    @Test
    void testCreateTask_missingTitle() throws Exception {
        TaskController.TaskCreateRequest request = new TaskController.TaskCreateRequest();
        request.setDescription("No title");
        // No title set

        mockMvc.perform(post("/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testListTasks() throws Exception {
        given(taskService.listTasks()).willReturn(List.of(sampleTask1, sampleTask2));

        mockMvc.perform(get("/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].title", is("Task One")))
                .andExpect(jsonPath("$[0].description", is("Description 1")))
                .andExpect(jsonPath("$[1].id", is(2)))
                .andExpect(jsonPath("$[1].title", is("Task Two")))
                .andExpect(jsonPath("$[1].description", is("Description 2")));

        then(taskService).should().listTasks();
    }
}
