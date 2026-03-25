package com.zynkspace.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

/**
 * Entity representing a Project
 */
@Entity
@Table(name = "projects")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(length = 500)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProjectStatus status;

    // Many projects belong to one department
    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    // One project has one project lead (User)
    @OneToOne
    @JoinColumn(name = "project_lead_id")
    private User projectLead;

    // One project has many tasks
    @OneToMany(mappedBy = "project")
    @JsonIgnore  // Prevent infinite recursion
    private List<Task> tasks;

    // One project has many channels
    @OneToMany(mappedBy = "project")
    @JsonIgnore  // Prevent infinite recursion
    private List<Channel> channels;

    // Constructors
    public Project() {}

    public Project(Long id, String name, String description, ProjectStatus status, 
                   Department department, User projectLead, List<Task> tasks, List<Channel> channels) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.status = status;
        this.department = department;
        this.projectLead = projectLead;
        this.tasks = tasks;
        this.channels = channels;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ProjectStatus getStatus() {
        return status;
    }

    public void setStatus(ProjectStatus status) {
        this.status = status;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public User getProjectLead() {
        return projectLead;
    }

    public void setProjectLead(User projectLead) {
        this.projectLead = projectLead;
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
    }

    public List<Channel> getChannels() {
        return channels;
    }

    public void setChannels(List<Channel> channels) {
        this.channels = channels;
    }
}
