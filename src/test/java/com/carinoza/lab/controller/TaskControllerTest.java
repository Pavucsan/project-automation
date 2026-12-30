package com.carinoza.lab.controller;

import com.carinoza.lab.model.Task;
import com.carinoza.lab.model.TaskRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TaskController.class)
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private String asJson(String title, String description) {
        return "{" +
                "\"title\":\"" + title + "\"," +
                "\"description\":\"" + description + "\"}";
    }

    @Test
    void createTaskShouldReturnCreatedTask() throws Exception {
        String json = asJson("Test Task", "Description");
        MvcResult mvcResult = mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isCreated())
                .andReturn();

        String content = mvcResult.getResponse().getContentAsString();
        assertThat(content).contains("Test Task");
        assertThat(content).contains("Description");
        assertThat(content).contains("id");
    }

    @Test
    void createTaskWithBlankTitleShouldReturnBadRequest() throws Exception {
        String json = asJson("", "Description");
        mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest());
    }

    @Test
    void listTasksShouldReturnAllCreatedTasks() throws Exception {
        String task1 = asJson("Task 1", "Desc 1");
        String task2 = asJson("Task 2", "Desc 2");

        mockMvc.perform(post("/api/tasks").contentType(MediaType.APPLICATION_JSON).content(task1))
                .andExpect(status().isCreated());
        mockMvc.perform(post("/api/tasks").contentType(MediaType.APPLICATION_JSON).content(task2))
                .andExpect(status().isCreated());

        MvcResult mvcResult = mockMvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andReturn();

        String content = mvcResult.getResponse().getContentAsString();
        assertThat(content).contains("Task 1");
        assertThat(content).contains("Task 2");
    }
}