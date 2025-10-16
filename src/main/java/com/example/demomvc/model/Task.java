package com.example.demomvc.model;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Task {
    private long id;
    private String title; // "Tarefa: [valor]"
    private String firstName;
    private String ru;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dueDate;
    private LocalDateTime createdDate;

    public Task() {}

    public Task(String title, String firstName, String ru, LocalDate dueDate, LocalDateTime createdDate) {
        this.title = title;
        this.firstName = firstName;
        this.ru = ru;
        this.dueDate = dueDate;
        this.createdDate = createdDate;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getRu() { return ru; }
    public void setRu(String ru) { this.ru = ru; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
}