package com.example.taskmanager.dto.request;

import com.example.taskmanager.model.enums.Priority;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class CreateTaskRequest {

    @NotBlank(message = "Title is required")
    private String title;

    private String description;

    @NotBlank(message = "Project ID is required")
    private String projectId;

    private String categoryId;
    private String assignedToId;
    private Priority priority = Priority.MEDIUM;
    private List<String> tags;
    private Integer estimatedHours;
    private LocalDateTime startDate;
    private LocalDateTime dueDate;

}