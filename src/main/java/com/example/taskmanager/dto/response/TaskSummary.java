package com.example.taskmanager.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
@AllArgsConstructor
public class TaskSummary {
    private long totalTasks;
    private long todoTasks;
    private long inProgressTasks;
    private long completedTasks;
}