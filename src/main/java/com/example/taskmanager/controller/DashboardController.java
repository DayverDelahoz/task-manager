package com.example.taskmanager.controller;

import com.example.taskmanager.dto.response.TaskSummary;
import com.example.taskmanager.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class DashboardController {

    private final TaskService taskService;

    @GetMapping("/stats")
    public ResponseEntity<TaskSummary> getTaskStats() {
        TaskSummary summary = taskService.getTaskSummary();
        return ResponseEntity.ok(summary);
    }

    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Task Manager API is running!");
    }
}