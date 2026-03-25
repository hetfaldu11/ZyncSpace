package com.zynkspace.service;

import com.zynkspace.entity.Department;
import com.zynkspace.exception.ResourceNotFoundException;
import com.zynkspace.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service for Department CRUD operations
 */
@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    /**
     * Create a new department
     */
    public Department create(Department department) {
        return departmentRepository.save(department);
    }

    /**
     * Get all departments
     */
    public List<Department> getAll() {
        return departmentRepository.findAll();
    }

    /**
     * Get department by ID
     */
    public Department getById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
    }

    /**
     * Update department
     */
    public Department update(Long id, Department department) {
        Department existing = getById(id);
        existing.setName(department.getName());
        existing.setHead(department.getHead());
        return departmentRepository.save(existing);
    }

    /**
     * Delete department
     */
    public void delete(Long id) {
        Department department = getById(id);
        departmentRepository.delete(department);
    }
}
