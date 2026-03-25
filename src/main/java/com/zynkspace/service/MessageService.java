package com.zynkspace.service;

import com.zynkspace.entity.Channel;
import com.zynkspace.entity.Message;
import com.zynkspace.entity.User;
import com.zynkspace.exception.ResourceNotFoundException;
import com.zynkspace.repository.ChannelRepository;
import com.zynkspace.repository.MessageRepository;
import com.zynkspace.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Service for Message operations
 */
@Service
public class MessageService {

    @Autowired
    private MessageRepository messageRepository;

    @Autowired
    private ChannelRepository channelRepository;

    @Autowired
    private UserRepository userRepository;

    /**
     * Send message to a channel
     */
    public Message sendMessage(Long channelId, Message message, String senderEmail) {
        // Get channel
        Channel channel = channelRepository.findById(channelId)
                .orElseThrow(() -> new ResourceNotFoundException("Channel not found with id: " + channelId));
        
        // Get sender user
        User sender = userRepository.findByEmail(senderEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + senderEmail));
        
        // Set channel, sender, and timestamp
        message.setChannel(channel);
        message.setSender(sender);
        message.setTimestamp(LocalDateTime.now());
        
        return messageRepository.save(message);
    }

    /**
     * Get all messages by channel ID
     */
    public List<Message> getMessagesByChannel(Long channelId) {
        // Check if channel exists
        channelRepository.findById(channelId)
                .orElseThrow(() -> new ResourceNotFoundException("Channel not found with id: " + channelId));
        
        return messageRepository.findByChannelIdOrderByTimestampAsc(channelId);
    }

    /**
     * Get message by ID
     */
    public Message getById(Long id) {
        return messageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Message not found with id: " + id));
    }

    /**
     * Delete message
     */
    public void delete(Long id) {
        Message message = getById(id);
        messageRepository.delete(message);
    }
}
