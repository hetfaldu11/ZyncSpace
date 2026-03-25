package com.zynkspace.controller;

import com.zynkspace.entity.Project;
import com.zynkspace.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller for Project CRUD operations
 */
@RestController
@RequestMapping("/api")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    /**
     * Create a new project
     * POST /api/projects
     * Only DEPT_HEAD can create
     */
    @PreAuthorize("hasRole('DEPT_HEAD')")
    @PostMapping("/projects")
    public ResponseEntity<Project> create(@RequestBody Project project) {
        Project created = projectService.create(project);
        return ResponseEntity.ok(created);
    }

    /**
     * Get all projects
     * GET /api/projects
     * All authenticated users can view
     */
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/projects")
    public ResponseEntity<List<Project>> getAll() {
        List<Project> projects = projectService.getAll();
        return ResponseEntity.ok(projects);
    }

    /**
     * Get project by ID
     * GET /api/projects/{id}
     * All authenticated users can view
     */
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/projects/{id}")
    public ResponseEntity<Project> getById(@PathVariable Long id) {
        Project project = projectService.getById(id);
        return ResponseEntity.ok(project);
    }

    /**
     * Update project
     * PUT /api/projects/{id}
     * Only DEPT_HEAD can update
     */
    @PreAuthorize("hasRole('DEPT_HEAD')")
    @PutMapping("/projects/{id}")
    public ResponseEntity<Project> update(@PathVariable Long id, @RequestBody Project project) {
        Project updated = projectService.update(id, project);
        return ResponseEntity.ok(updated);
    }

    /**
     * Delete project
     * DELETE /api/projects/{id}
     * Only DEPT_HEAD can delete
     */
    @PreAuthorize("hasRole('DEPT_HEAD')")
    @DeleteMapping("/projects/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        projectService.delete(id);
        return ResponseEntity.ok("Project deleted successfully");
    }

    /**
     * Create project for a specific department
     * POST /api/departments/{deptId}/projects
     * Only DEPT_HEAD can create
     */
    @PreAuthorize("hasRole('DEPT_HEAD')")
    @PostMapping("/departments/{deptId}/projects")
    public ResponseEntity<Project> createForDepartment(@PathVariable Long deptId, @RequestBody Project project) {
        Project created = projectService.createForDepartment(deptId, project);
        return ResponseEntity.ok(created);
    }

    /**
     * Get all projects by department ID
     * GET /api/departments/{deptId}/projects
     * All authenticated users can view
     */
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/departments/{deptId}/projects")
    public ResponseEntity<List<Project>> getByDepartment(@PathVariable Long deptId) {
        List<Project> projects = projectService.getByDepartmentId(deptId);
        return ResponseEntity.ok(projects);
    }

    /**
     * Assign project lead to a project
     * PUT /api/projects/{projectId}/assign-lead/{userId}
     * Only DEPT_HEAD can assign project lead
     */
    @PreAuthorize("hasRole('DEPT_HEAD')")
    @PutMapping("/projects/{projectId}/assign-lead/{userId}")
    public ResponseEntity<Project> assignProjectLead(@PathVariable Long projectId, @PathVariable Long userId) {
        Project project = projectService.assignProjectLead(projectId, userId);
        return ResponseEntity.ok(project);
    }
    
    /**
     * Get project progress
     * GET /api/projects/{projectId}/progress
     * All authenticated users can view
     */
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/projects/{projectId}/progress")
    public ResponseEntity<java.util.Map<String, Object>> getProgress(@PathVariable Long projectId) {
        java.util.Map<String, Object> progress = projectService.getProjectProgress(projectId);
        return ResponseEntity.ok(progress);
    }
}
