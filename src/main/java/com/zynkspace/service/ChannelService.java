package com.zynkspace.service;

import com.zynkspace.entity.Channel;
import com.zynkspace.entity.Project;
import com.zynkspace.entity.User;
import com.zynkspace.exception.ResourceNotFoundException;
import com.zynkspace.repository.ChannelRepository;
import com.zynkspace.repository.ProjectRepository;
import com.zynkspace.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service for Channel operations
 */
@Service
public class ChannelService {

    @Autowired
    private ChannelRepository channelRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private UserRepository userRepository;

    /**
     * Create channel for a specific project (only project lead)
     */
    public Channel createChannel(Long projectId, Channel channel, String email) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + projectId));
        
        // Validate that user is project lead
        validateProjectLead(project, email);
        
        channel.setProject(project);
        return channelRepository.save(channel);
    }

    /**
     * Get all channels by project ID
     */
    public List<Channel> getChannelsByProject(Long projectId) {
        // Check if project exists
        projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + projectId));
        
        return channelRepository.findByProjectId(projectId);
    }

    /**
     * Get channel by ID
     */
    public Channel getById(Long id) {
        return channelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Channel not found with id: " + id));
    }

    /**
     * Delete channel (only project lead)
     */
    public void delete(Long id, String email) {
        Channel channel = getById(id);
        
        if (channel.getProject() != null) {
            validateProjectLead(channel.getProject(), email);
        }
        
        channelRepository.delete(channel);
    }

    /**
     * Validate that the current user is the project lead
     */
    private void validateProjectLead(Project project, String email) {
        if (project.getProjectLead() == null) {
            throw new RuntimeException("No project lead assigned to this project");
        }
        
        if (!project.getProjectLead().getEmail().equals(email)) {
            throw new RuntimeException("Access denied: Only the project lead can perform this action");
        }
    }
}
