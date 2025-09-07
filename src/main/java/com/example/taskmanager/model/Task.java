package com.example.taskmanager.model;

import com.example.taskmanager.model.enums.Priority;
import com.example.taskmanager.model.enums.TaskStatus;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@Document(collection = "tasks")
public class Task {

    @Id
    private String id;

    @NotBlank
    private String title;

    private String description;
    private String projectId;
    private String categoryId;
    private String assignedToId;
    private TaskStatus status = TaskStatus.TODO;
    private Priority priority = Priority.MEDIUM;
    private List<String> tags;
    private Integer estimatedHours;
    private Integer actualHours = 0;
    private LocalDateTime startDate;
    private LocalDateTime dueDate;
    private LocalDateTime completedAt;
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();

    public Task(String title, String description, String projectId) {
        this();
        this.title = title;
        this.description = description;
        this.projectId = projectId;
    }

    // Custom setter para manejar lógica de completado
    public void setStatus(TaskStatus status) {
        this.status = status;
        if (status == TaskStatus.DONE && this.completedAt == null) {
            this.completedAt = LocalDateTime.now();
        }
    }
}