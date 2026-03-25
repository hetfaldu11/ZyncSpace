package com.zynkspace.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

/**
 * Entity representing a Department
 */
@Entity
@Table(name = "departments")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    // One department has one head (User)
    @OneToOne
    @JoinColumn(name = "head_id")
    private User head;

    // One department has many users
    @OneToMany(mappedBy = "department")
    @JsonIgnore  // Prevent infinite recursion
    private List<User> users;

    // One department has many projects
    @OneToMany(mappedBy = "department")
    @JsonIgnore  // Prevent infinite recursion
    private List<Project> projects;

    // Constructors
    public Department() {}

    public Department(Long id, String name, User head, List<User> users, List<Project> projects) {
        this.id = id;
        this.name = name;
        this.head = head;
        this.users = users;
        this.projects = projects;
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

    public User getHead() {
        return head;
    }

    public void setHead(User head) {
        this.head = head;
    }

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }
}
