package com.carinoza.lab.model;

public class TaskCreateRequest {
    private String title;
    private String description;

    public TaskCreateRequest() {
    }

    public TaskCreateRequest(String title, String description) {
        this.title = title;
        this.description = description;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
