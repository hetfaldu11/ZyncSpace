package com.zynkspace.controller;

import com.zynkspace.entity.Task;
import com.zynkspace.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller for Task CRUD operations
 */
@RestController
@RequestMapping("/api")
public class TaskController {

    @Autowired
    private TaskService taskService;

    /**
     * Create a new task
     * POST /api/tasks
     * Any authenticated user can create (will be validated in service)
     */
    @PreAuthorize("isAuthenticated()")
    @PostMapping("/tasks")
    public ResponseEntity<Task> create(@RequestBody Task task, Authentication authentication) {
        String email = authentication.getName();
        Task created = taskService.create(task, email);
        return ResponseEntity.ok(created);
    }

    /**
     * Get all tasks
     * GET /api/tasks
     * All authenticated users can view
     */
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/tasks")
    public ResponseEntity<List<Task>> getAll() {
        List<Task> tasks = taskService.getAll();
        return ResponseEntity.ok(tasks);
    }

    /**
     * Get task by ID
     * GET /api/tasks/{id}
     * All authenticated users can view
     */
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/tasks/{id}")
    public ResponseEntity<Task> getById(@PathVariable Long id) {
        Task task = taskService.getById(id);
        return ResponseEntity.ok(task);
    }

    /**
     * Update task
     * PUT /api/tasks/{id}
     * EMPLOYEE can update their assigned tasks, Project Lead can update any task in their project
     */
    @PreAuthorize("isAuthenticated()")
    @PutMapping("/tasks/{id}")
    public ResponseEntity<Task> update(@PathVariable Long id, @RequestBody Task task, Authentication authentication) {
        String email = authentication.getName();
        Task updated = taskService.update(id, task, email);
        return ResponseEntity.ok(updated);
    }

    /**
     * Delete task
     * DELETE /api/tasks/{id}
     * Only project lead of that task's project can delete
     */
    @PreAuthorize("isAuthenticated()")
    @DeleteMapping("/tasks/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id, Authentication authentication) {
        String email = authentication.getName();
        taskService.delete(id, email);
        return ResponseEntity.ok("Task deleted successfully");
    }

    /**
     * Create task for a specific project
     * POST /api/projects/{projectId}/tasks
     * Only project lead of that project can create tasks
     */
    @PreAuthorize("isAuthenticated()")
    @PostMapping("/projects/{projectId}/tasks")
    public ResponseEntity<Task> createForProject(@PathVariable Long projectId, @RequestBody Task task, Authentication authentication) {
        String email = authentication.getName();
        Task created = taskService.createForProject(projectId, task, email);
        return ResponseEntity.ok(created);
    }

    /**
     * Get all tasks by project ID
     * GET /api/projects/{projectId}/tasks
     * All authenticated users can view
     */
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/projects/{projectId}/tasks")
    public ResponseEntity<List<Task>> getByProject(@PathVariable Long projectId) {
        List<Task> tasks = taskService.getByProjectId(projectId);
        return ResponseEntity.ok(tasks);
    }

    /**
     * Get all tasks assigned to a specific employee
     * GET /api/users/{userId}/tasks
     * All authenticated users can view
     */
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/users/{userId}/tasks")
    public ResponseEntity<List<Task>> getByEmployee(@PathVariable Long userId) {
        List<Task> tasks = taskService.getByEmployeeId(userId);
        return ResponseEntity.ok(tasks);
    }

    /**
     * Get all tasks by project and employee
     * GET /api/projects/{projectId}/users/{userId}/tasks
     * All authenticated users can view
     */
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/projects/{projectId}/users/{userId}/tasks")
    public ResponseEntity<List<Task>> getByProjectAndEmployee(@PathVariable Long projectId, @PathVariable Long userId) {
        List<Task> tasks = taskService.getByProjectAndEmployee(projectId, userId);
        return ResponseEntity.ok(tasks);
    }

    /**
     * Assign task to an employee
     * PUT /api/tasks/{taskId}/assign/{userId}
     * Only project lead of that task's project can assign
     */
    @PreAuthorize("isAuthenticated()")
    @PutMapping("/tasks/{taskId}/assign/{userId}")
    public ResponseEntity<Task> assignToEmployee(@PathVariable Long taskId, @PathVariable Long userId, Authentication authentication) {
        String email = authentication.getName();
        Task task = taskService.assignToEmployee(taskId, userId, email);
        return ResponseEntity.ok(task);
    }
    
    /**
     * Update task status
     * PUT /api/tasks/{taskId}/status
     * Only assigned employee can update status
     */
    @PreAuthorize("isAuthenticated()")
    @PutMapping("/tasks/{taskId}/status")
    public ResponseEntity<Task> updateStatus(@PathVariable Long taskId, @RequestBody java.util.Map<String, String> request, Authentication authentication) {
        String email = authentication.getName();
        String status = request.get("status");
        
        if (status == null || status.isEmpty()) {
            throw new RuntimeException("Status is required");
        }
        
        Task task = taskService.updateTaskStatus(taskId, status, email);
        return ResponseEntity.ok(task);
    }
    
    /**
     * Get tasks by status
     * GET /api/tasks?status=IN_PROGRESS
     * All authenticated users can view
     */
    @PreAuthorize("isAuthenticated()")
    @GetMapping(value = "/tasks", params = "status")
    public ResponseEntity<List<Task>> getByStatus(@RequestParam String status) {
        List<Task> tasks = taskService.getByStatus(status);
        return ResponseEntity.ok(tasks);
    }
}
