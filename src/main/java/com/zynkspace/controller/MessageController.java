package com.zynkspace.controller;

import com.zynkspace.entity.Message;
import com.zynkspace.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller for Message operations
 */
@RestController
@RequestMapping("/api")
public class MessageController {

    @Autowired
    private MessageService messageService;

    /**
     * Send message to a channel
     * POST /api/channels/{channelId}/messages
     * All authenticated users can send messages
     */
    @PreAuthorize("isAuthenticated()")
    @PostMapping("/channels/{channelId}/messages")
    public ResponseEntity<Message> sendMessage(@PathVariable Long channelId, @RequestBody Message message, Authentication authentication) {
        String senderEmail = authentication.getName();
        Message sent = messageService.sendMessage(channelId, message, senderEmail);
        return ResponseEntity.ok(sent);
    }

    /**
     * Get all messages by channel ID
     * GET /api/channels/{channelId}/messages
     * All authenticated users can view
     */
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/channels/{channelId}/messages")
    public ResponseEntity<List<Message>> getMessagesByChannel(@PathVariable Long channelId) {
        List<Message> messages = messageService.getMessagesByChannel(channelId);
        return ResponseEntity.ok(messages);
    }

    /**
     * Get message by ID
     * GET /api/messages/{id}
     * All authenticated users can view
     */
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/messages/{id}")
    public ResponseEntity<Message> getById(@PathVariable Long id) {
        Message message = messageService.getById(id);
        return ResponseEntity.ok(message);
    }

    /**
     * Delete message
     * DELETE /api/messages/{id}
     * All authenticated users can delete
     */
    @PreAuthorize("isAuthenticated()")
    @DeleteMapping("/messages/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        messageService.delete(id);
        return ResponseEntity.ok("Message deleted successfully");
    }
}
