package com.learn.project_management_system.model;

public class Task {
    private static int idValue = 0;
    private Integer id;
    private String title;
    private String completed;

    public Task(String title) {
        this.id = idValue++;
        this.title = title;
        this.completed = "pending";
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCompleted() {
        return completed;
    }

    public void setCompleted(String completed) {
        this.completed = completed;
    }
}
