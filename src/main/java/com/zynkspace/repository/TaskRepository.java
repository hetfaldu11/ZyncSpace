package com.zynkspace.repository;

import com.zynkspace.entity.Task;
import com.zynkspace.entity.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for Task entity
 */
@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    
    /**
     * Find all tasks by project ID
     */
    List<Task> findByProjectId(Long projectId);
    
    /**
     * Find all tasks assigned to a specific user
     */
    List<Task> findByAssignedToId(Long userId);
    
    /**
     * Find all tasks by project ID and assigned user ID
     */
    List<Task> findByProjectIdAndAssignedToId(Long projectId, Long userId);
    
    /**
     * Find all tasks by status
     */
    List<Task> findByStatus(TaskStatus status);
    
    /**
     * Count tasks by project ID and status
     */
    long countByProjectIdAndStatus(Long projectId, TaskStatus status);
    
    /**
     * Count tasks by project ID
     */
    long countByProjectId(Long projectId);
}
