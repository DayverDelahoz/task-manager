package com.example.taskmanager.repository;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.model.enums.TaskStatus;
import com.example.taskmanager.model.enums.Priority;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TaskRepository extends MongoRepository<Task, String> {
    List<Task> findByProjectId(String projectId);
    List<Task> findByAssignedToId(String assignedToId);
    List<Task> findByStatus(TaskStatus status);
    List<Task> findByCategoryId(String categoryId);
    List<Task> findByPriority(Priority priority);

    @Query("{'title': {$regex: ?0, $options: 'i'}}")
    List<Task> findByTitleContainingIgnoreCase(String title);

    @Query("{'tags': {$in: [?0]}}")
    List<Task> findByTagsContaining(String tag);

    List<Task> findByProjectIdAndStatus(String projectId, TaskStatus status);
}