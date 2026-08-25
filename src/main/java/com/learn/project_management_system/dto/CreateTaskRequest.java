package com.learn.project_management_system.dto;

import jakarta.validation.constraints.NotNull;

public class CreateTaskRequest {
    @NotNull
    private String title;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
