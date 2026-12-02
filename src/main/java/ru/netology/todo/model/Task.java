package ru.netology.todo.model;

import java.time.LocalDate;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Task {

    private Long id;
    @NotBlank(message = "Название задачи нне должно быть пустым")
    @Size(max = 225, message = "Название слишком длинное")
    private String title;
    private boolean completed;
    private LocalDate createdAt;

    public Task() {
    }

    public Task(Long id, String title, boolean completed, LocalDate createdAt) {
        this.id = id;
        this.title = title;
        this.completed = completed;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }
    public LocalDate getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDate createdAt) { this.createdAt = createdAt; }
}
