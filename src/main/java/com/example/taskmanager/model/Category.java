package com.example.taskmanager.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Data
@Document(collection = "categories")
public class Category {

    @Id
    private String id;

    @NotBlank
    private String name;

    private String description;
    private String color = "#3498db";
    private LocalDateTime createdAt;

    public Category() {
        this.createdAt = LocalDateTime.now();
    }

    public Category(String name, String description, String color) {
        this();
        this.name = name;
        this.description = description;
        this.color = color;
    }
}