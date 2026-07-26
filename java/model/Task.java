package java.model;

import java.time.LocalDateTime;
import java.util.UUID;


// No any logic in this class, just a data model for Task entity
public class Task {
    public UUID id;
    public String title;
    public String description;
    public LocalDateTime dueDate;
    public LocalDateTime createdAt;
    public LocalDateTime updatedAt;
    public Status status;

    public enum Status {
        PENDING,
        IN_PROGRESS,
        COMPLETED
    }
    
    public Task(UUID id, String title, String description, LocalDateTime dueDate, LocalDateTime createdAt,
            LocalDateTime updatedAt, Status status) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.status = status;
    }
    
    public Task() {
        // Default constructor
    }


    // ========== Getters ==========
    public UUID getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getDueDate() {
        return dueDate;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public Status getStatus() {
        return status;
    }

    // ========== Setters ==========

    public void setId(UUID id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

}