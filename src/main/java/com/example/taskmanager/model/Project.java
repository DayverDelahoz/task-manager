package com.example.taskmanager.model;

import com.example.taskmanager.model.enums.Priority;
import com.example.taskmanager.model.enums.ProjectStatus;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Data
@Document(collection = "projects")
public class Project {

    @Id
    private String id;

    @NotBlank
    private String name;

    private String description;
    private String ownerId;
    private ProjectStatus status = ProjectStatus.PLANNING;
    private Priority priority = Priority.MEDIUM;
    private LocalDateTime startDate;
    private LocalDateTime dueDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Project() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public Project(String name, String description, String ownerId) {
        this();
        this.name = name;
        this.description = description;
        this.ownerId = ownerId;
    }
}