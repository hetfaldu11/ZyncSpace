package com.zynkspace.service;

import com.zynkspace.entity.Department;
import com.zynkspace.entity.Project;
import com.zynkspace.entity.User;
import com.zynkspace.exception.ResourceNotFoundException;
import com.zynkspace.repository.DepartmentRepository;
import com.zynkspace.repository.ProjectRepository;
import com.zynkspace.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service for Project CRUD operations
 */
@Service
public class ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private UserRepository userRepository;

    /**
     * Create a new project
     */
    public Project create(Project project) {
        return projectRepository.save(project);
    }

    /**
     * Get all projects
     */
    public List<Project> getAll() {
        return projectRepository.findAll();
    }

    /**
     * Get project by ID
     */
    public Project getById(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + id));
    }

    /**
     * Update project
     */
    public Project update(Long id, Project project) {
        Project existing = getById(id);
        existing.setName(project.getName());
        existing.setDescription(project.getDescription());
        existing.setStatus(project.getStatus());
        existing.setDepartment(project.getDepartment());
        existing.setProjectLead(project.getProjectLead());
        return projectRepository.save(existing);
    }

    /**
     * Delete project
     */
    public void delete(Long id) {
        Project project = getById(id);
        projectRepository.delete(project);
    }

    /**
     * Create project for a specific department
     */
    public Project createForDepartment(Long deptId, Project project) {
        Department department = departmentRepository.findById(deptId)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + deptId));
        
        project.setDepartment(department);
        return projectRepository.save(project);
    }

    /**
     * Get all projects by department ID
     */
    public List<Project> getByDepartmentId(Long deptId) {
        // Check if department exists
        departmentRepository.findById(deptId)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + deptId));
        
        return projectRepository.findByDepartmentId(deptId);
    }

    /**
     * Assign project lead to a project
     */
    public Project assignProjectLead(Long projectId, Long userId) {
        Project project = getById(projectId);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
        
        project.setProjectLead(user);
        return projectRepository.save(project);
    }
    
    /**
     * Get project progress
     */
    public java.util.Map<String, Object> getProjectProgress(Long projectId) {
        // Check if project exists
        Project project = getById(projectId);
        
        // Count total tasks
        long totalTasks = project.getTasks() != null ? project.getTasks().size() : 0;
        
        // Count completed tasks
        long completedTasks = 0;
        if (project.getTasks() != null) {
            completedTasks = project.getTasks().stream()
                    .filter(task -> task.getStatus() == com.zynkspace.entity.TaskStatus.DONE)
                    .count();
        }
        
        // Calculate progress percentage
        double progress = 0;
        if (totalTasks > 0) {
            progress = (completedTasks * 100.0) / totalTasks;
        }
        
        // Create response map
        java.util.Map<String, Object> response = new java.util.HashMap<>();
        response.put("totalTasks", totalTasks);
        response.put("completedTasks", completedTasks);
        response.put("progress", Math.round(progress * 100.0) / 100.0); // Round to 2 decimal places
        
        return response;
    }
}
