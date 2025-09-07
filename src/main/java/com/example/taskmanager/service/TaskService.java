package com.example.taskmanager.service;

import com.example.taskmanager.dto.request.CreateTaskRequest;
import com.example.taskmanager.dto.response.TaskSummary;
import com.example.taskmanager.exception.ResourceNotFoundException;
import com.example.taskmanager.model.Task;
import com.example.taskmanager.model.enums.TaskStatus;
import com.example.taskmanager.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final ProjectService projectService;
    private final CategoryService categoryService;
    private final UserService userService;

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Task getTaskById(String id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
    }

    public List<Task> getTasksByProject(String projectId) {
        // Verify project exists
        projectService.getProjectById(projectId);
        return taskRepository.findByProjectId(projectId);
    }

    public List<Task> getTasksByAssignee(String assigneeId) {
        // Verify user exists
        userService.getUserById(assigneeId);
        return taskRepository.findByAssignedToId(assigneeId);
    }

    public List<Task> getTasksByStatus(TaskStatus status) {
        return taskRepository.findByStatus(status);
    }

    public List<Task> searchTasks(String query) {
        return taskRepository.findByTitleContainingIgnoreCase(query);
    }

    public Task createTask(CreateTaskRequest request) {
        // Verify project exists
        projectService.getProjectById(request.getProjectId());

        // Verify category exists if provided
        if (request.getCategoryId() != null) {
            categoryService.getCategoryById(request.getCategoryId());
        }

        // Verify assignee exists if provided
        if (request.getAssignedToId() != null) {
            userService.getUserById(request.getAssignedToId());
        }

        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setProjectId(request.getProjectId());
        task.setCategoryId(request.getCategoryId());
        task.setAssignedToId(request.getAssignedToId());
        task.setPriority(request.getPriority());
        task.setTags(request.getTags());
        task.setEstimatedHours(request.getEstimatedHours());
        task.setStartDate(request.getStartDate());
        task.setDueDate(request.getDueDate());

        return taskRepository.save(task);
    }

    public Task updateTask(String id, CreateTaskRequest request) {
        Task task = getTaskById(id);

        // Verify project exists if changed
        if (!task.getProjectId().equals(request.getProjectId())) {
            projectService.getProjectById(request.getProjectId());
        }

        // Verify category exists if provided
        if (request.getCategoryId() != null) {
            categoryService.getCategoryById(request.getCategoryId());
        }

        // Verify assignee exists if provided
        if (request.getAssignedToId() != null) {
            userService.getUserById(request.getAssignedToId());
        }

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setProjectId(request.getProjectId());
        task.setCategoryId(request.getCategoryId());
        task.setAssignedToId(request.getAssignedToId());
        task.setPriority(request.getPriority());
        task.setTags(request.getTags());
        task.setEstimatedHours(request.getEstimatedHours());
        task.setStartDate(request.getStartDate());
        task.setDueDate(request.getDueDate());
        task.setUpdatedAt(LocalDateTime.now());

        return taskRepository.save(task);
    }

    public Task updateTaskStatus(String id, TaskStatus status) {
        Task task = getTaskById(id);
        task.setStatus(status);
        task.setUpdatedAt(LocalDateTime.now());
        return taskRepository.save(task);
    }

    public void deleteTask(String id) {
        Task task = getTaskById(id);
        taskRepository.delete(task);
    }

    public TaskSummary getTaskSummary() {
        List<Task> allTasks = taskRepository.findAll();

        long total = allTasks.size();
        long todo = allTasks.stream().filter(t -> t.getStatus() == TaskStatus.TODO).count();
        long inProgress = allTasks.stream().filter(t -> t.getStatus() == TaskStatus.IN_PROGRESS).count();
        long completed = allTasks.stream().filter(t -> t.getStatus() == TaskStatus.DONE).count();

        return new TaskSummary(total, todo, inProgress, completed);
    }
}