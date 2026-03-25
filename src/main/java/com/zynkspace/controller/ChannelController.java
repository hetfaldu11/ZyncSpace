package com.zynkspace.controller;

import com.zynkspace.entity.Channel;
import com.zynkspace.service.ChannelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller for Channel operations
 */
@RestController
@RequestMapping("/api")
public class ChannelController {

    @Autowired
    private ChannelService channelService;

    /**
     * Create channel for a specific project
     * POST /api/projects/{projectId}/channels
     * Only project lead can create channels
     */
    @PreAuthorize("isAuthenticated()")
    @PostMapping("/projects/{projectId}/channels")
    public ResponseEntity<Channel> createChannel(@PathVariable Long projectId, @RequestBody Channel channel, Authentication authentication) {
        String email = authentication.getName();
        Channel created = channelService.createChannel(projectId, channel, email);
        return ResponseEntity.ok(created);
    }

    /**
     * Get all channels by project ID
     * GET /api/projects/{projectId}/channels
     * All authenticated users can view
     */
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/projects/{projectId}/channels")
    public ResponseEntity<List<Channel>> getChannelsByProject(@PathVariable Long projectId) {
        List<Channel> channels = channelService.getChannelsByProject(projectId);
        return ResponseEntity.ok(channels);
    }

    /**
     * Get channel by ID
     * GET /api/channels/{id}
     * All authenticated users can view
     */
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/channels/{id}")
    public ResponseEntity<Channel> getById(@PathVariable Long id) {
        Channel channel = channelService.getById(id);
        return ResponseEntity.ok(channel);
    }

    /**
     * Delete channel
     * DELETE /api/channels/{id}
     * Only project lead can delete
     */
    @PreAuthorize("isAuthenticated()")
    @DeleteMapping("/channels/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id, Authentication authentication) {
        String email = authentication.getName();
        channelService.delete(id, email);
        return ResponseEntity.ok("Channel deleted successfully");
    }
}
