package com.todo.app.Dto;

import jakarta.validation.constraints.Size;

public class TaskDto {
    private Long id;

    @Size(min = 2, max = 100, message = "task should be at least 2 characters")
    private String task;

    private Boolean completed;

    public TaskDto() {}

    public TaskDto(Long id, String task, Boolean completed) {
        this.id = id;
        this.task = task;
        this.completed = completed;
    }

    // Getters and setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
    }

    public Boolean getCompleted() {
        return completed;
    }

    public void setCompleted(Boolean completed) {
        this.completed = completed;
    }

    @Override
    public String toString() {
        return "TaskDTO{" +
                "id=" + id +
                ", task='" + task + '\'' +
                ", completed=" + completed +
                '}';
    }
}
