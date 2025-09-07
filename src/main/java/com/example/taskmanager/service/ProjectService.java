package com.example.taskmanager.service;

import com.example.taskmanager.exception.ResourceNotFoundException;
import com.example.taskmanager.model.Project;
import com.example.taskmanager.model.enums.ProjectStatus;
import com.example.taskmanager.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final UserService userService;

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public Project getProjectById(String id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + id));
    }

    public List<Project> getProjectsByOwner(String ownerId) {
        // Verify owner exists
        userService.getUserById(ownerId);
        return projectRepository.findByOwnerId(ownerId);
    }

    public List<Project> getProjectsByStatus(ProjectStatus status) {
        return projectRepository.findByStatus(status);
    }

    public Project createProject(Project project) {
        // Verify owner exists
        userService.getUserById(project.getOwnerId());
        return projectRepository.save(project);
    }

    public Project updateProject(String id, Project projectDetails) {
        Project project = getProjectById(id);

        // Verify owner exists if changed
        if (!project.getOwnerId().equals(projectDetails.getOwnerId())) {
            userService.getUserById(projectDetails.getOwnerId());
        }

        project.setName(projectDetails.getName());
        project.setDescription(projectDetails.getDescription());
        project.setOwnerId(projectDetails.getOwnerId());
        project.setStatus(projectDetails.getStatus());
        project.setPriority(projectDetails.getPriority());
        project.setStartDate(projectDetails.getStartDate());
        project.setDueDate(projectDetails.getDueDate());
        project.setUpdatedAt(LocalDateTime.now());

        return projectRepository.save(project);
    }

    public void deleteProject(String id) {
        Project project = getProjectById(id);
        projectRepository.delete(project);
    }
}