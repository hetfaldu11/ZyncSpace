package com.zynkspace.service;

import com.zynkspace.entity.Project;
import com.zynkspace.entity.Task;
import com.zynkspace.entity.User;
import com.zynkspace.exception.ResourceNotFoundException;
import com.zynkspace.repository.ProjectRepository;
import com.zynkspace.repository.TaskRepository;
import com.zynkspace.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service for Task CRUD operations
 */
@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private UserRepository userRepository;

    /**
     * Create a new task (with project lead validation)
     */
    public Task create(Task task, String email) {
        // Validate that user is project lead of the task's project
        if (task.getProject() != null) {
            validateProjectLead(task.getProject().getId(), email);
        }
        return taskRepository.save(task);
    }

    /**
     * Get all tasks
     */
    public List<Task> getAll() {
        return taskRepository.findAll();
    }

    /**
     * Get task by ID
     */
    public Task getById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
    }

    /**
     * Update task (with validation)
     */
    public Task update(Long id, Task task, String email) {
        Task existing = getById(id);
        
        // Check if user is project lead OR the assigned employee
        User currentUser = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        
        boolean isProjectLead = existing.getProject() != null && 
                                existing.getProject().getProjectLead() != null &&
                                existing.getProject().getProjectLead().getId().equals(currentUser.getId());
        
        boolean isAssignedEmployee = existing.getAssignedTo() != null &&
                                     existing.getAssignedTo().getId().equals(currentUser.getId());
        
        if (!isProjectLead && !isAssignedEmployee) {
            throw new RuntimeException("Access denied: You can only update tasks you're assigned to or tasks in projects you lead");
        }
        
        existing.setTitle(task.getTitle());
        existing.setDescription(task.getDescription());
        existing.setStatus(task.getStatus());
        existing.setDeadline(task.getDeadline());
        
        // Only project lead can change project and assignment
        if (isProjectLead) {
            existing.setProject(task.getProject());
            existing.setAssignedTo(task.getAssignedTo());
        }
        
        return taskRepository.save(existing);
    }

    /**
     * Delete task (only project lead)
     */
    public void delete(Long id, String email) {
        Task task = getById(id);
        if (task.getProject() != null) {
            validateProjectLead(task.getProject().getId(), email);
        }
        taskRepository.delete(task);
    }

    /**
     * Create task for a specific project (only project lead)
     */
    public Task createForProject(Long projectId, Task task, String email) {
        // Validate that user is project lead
        validateProjectLead(projectId, email);
        
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + projectId));
        
        task.setProject(project);
        return taskRepository.save(task);
    }

    /**
     * Get all tasks by project ID
     */
    public List<Task> getByProjectId(Long projectId) {
        projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + projectId));
        
        return taskRepository.findByProjectId(projectId);
    }

    /**
     * Get all tasks assigned to a specific employee
     */
    public List<Task> getByEmployeeId(Long userId) {
        userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
        
        return taskRepository.findByAssignedToId(userId);
    }

    /**
     * Get all tasks by project and employee
     */
    public List<Task> getByProjectAndEmployee(Long projectId, Long userId) {
        projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + projectId));
        
        userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
        
        return taskRepository.findByProjectIdAndAssignedToId(projectId, userId);
    }

    /**
     * Assign task to an employee (only project lead)
     */
    public Task assignToEmployee(Long taskId, Long userId, String email) {
        Task task = getById(taskId);
        
        // Validate that user is project lead
        if (task.getProject() != null) {
            validateProjectLead(task.getProject().getId(), email);
        }
        
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
        
        task.setAssignedTo(user);
        return taskRepository.save(task);
    }

    /**
     * Update task status (only assigned employee)
     */
    public Task updateTaskStatus(Long taskId, String status, String email) {
        Task task = getById(taskId);
        
        // Check if task is assigned
        if (task.getAssignedTo() == null) {
            throw new RuntimeException("Task is not assigned to anyone");
        }
        
        // Check if user is the assigned employee
        User currentUser = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        
        if (!task.getAssignedTo().getId().equals(currentUser.getId())) {
            throw new RuntimeException("Access denied: Only the assigned employee can update task status");
        }
        
        // Update status
        task.setStatus(com.zynkspace.entity.TaskStatus.valueOf(status));
        Task updated = taskRepository.save(task);
        
        // Auto-update project status if task belongs to a project
        if (task.getProject() != null) {
            updateProjectStatus(task.getProject().getId());
        }
        
        return updated;
    }
    
    /**
     * Get tasks by status
     */
    public List<Task> getByStatus(String status) {
        com.zynkspace.entity.TaskStatus taskStatus = com.zynkspace.entity.TaskStatus.valueOf(status);
        return taskRepository.findByStatus(taskStatus);
    }
    
    /**
     * Auto-update project status based on task statuses
     */
    private void updateProjectStatus(Long projectId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));
        
        long totalTasks = taskRepository.countByProjectId(projectId);
        
        // If no tasks, keep current status
        if (totalTasks == 0) {
            return;
        }
        
        long todoTasks = taskRepository.countByProjectIdAndStatus(projectId, com.zynkspace.entity.TaskStatus.TODO);
        long inProgressTasks = taskRepository.countByProjectIdAndStatus(projectId, com.zynkspace.entity.TaskStatus.IN_PROGRESS);
        long doneTasks = taskRepository.countByProjectIdAndStatus(projectId, com.zynkspace.entity.TaskStatus.DONE);
        
        // Determine project status
        if (doneTasks == totalTasks) {
            // All tasks done
            project.setStatus(com.zynkspace.entity.ProjectStatus.COMPLETED);
        } else if (inProgressTasks > 0 || doneTasks > 0) {
            // Some tasks in progress or done
            project.setStatus(com.zynkspace.entity.ProjectStatus.IN_PROGRESS);
        } else if (todoTasks == totalTasks) {
            // All tasks are TODO
            project.setStatus(com.zynkspace.entity.ProjectStatus.PLANNING);
        }
        
        projectRepository.save(project);
    }
    
    /**
     * Validate that the current user is the project lead
     */
    private void validateProjectLead(Long projectId, String email) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + projectId));
        
        if (project.getProjectLead() == null) {
            throw new RuntimeException("No project lead assigned to this project");
        }
        
        if (!project.getProjectLead().getEmail().equals(email)) {
            throw new RuntimeException("Access denied: Only the project lead can perform this action");
        }
    }
}
