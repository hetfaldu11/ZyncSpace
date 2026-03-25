package com.zynkspace.repository;

import com.zynkspace.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for Project entity
 */
@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    
    /**
     * Find all projects by department ID
     */
    List<Project> findByDepartmentId(Long departmentId);
}
