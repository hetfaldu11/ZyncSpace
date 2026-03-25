package com.zynkspace.controller;

import com.zynkspace.entity.Department;
import com.zynkspace.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller for Department CRUD operations
 */
@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    /**
     * Create a new department
     * POST /api/departments
     * Only ADMIN can create departments
     */
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<Department> create(@RequestBody Department department) {
        Department created = departmentService.create(department);
        return ResponseEntity.ok(created);
    }

    /**
     * Get all departments
     * GET /api/departments
     * All authenticated users can view
     */
    @PreAuthorize("isAuthenticated()")
    @GetMapping
    public ResponseEntity<List<Department>> getAll() {
        List<Department> departments = departmentService.getAll();
        return ResponseEntity.ok(departments);
    }

    /**
     * Get department by ID
     * GET /api/departments/{id}
     * All authenticated users can view
     */
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/{id}")
    public ResponseEntity<Department> getById(@PathVariable Long id) {
        Department department = departmentService.getById(id);
        return ResponseEntity.ok(department);
    }

    /**
     * Update department
     * PUT /api/departments/{id}
     * Only ADMIN can update
     */
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<Department> update(@PathVariable Long id, @RequestBody Department department) {
        Department updated = departmentService.update(id, department);
        return ResponseEntity.ok(updated);
    }

    /**
     * Delete department
     * DELETE /api/departments/{id}
     * Only ADMIN can delete
     */
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        departmentService.delete(id);
        return ResponseEntity.ok("Department deleted successfully");
    }
}
