package com.zynkspace.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * Entity representing a Message in a channel
 */
@Entity
@Table(name = "messages")
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 2000)
    private String content;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    // Many messages belong to one channel
    @ManyToOne
    @JoinColumn(name = "channel_id")
    private Channel channel;

    // Each message is sent by one user
    @ManyToOne
    @JoinColumn(name = "sender_id")
    private User sender;

    // Constructors
    public Message() {}

    public Message(Long id, String content, LocalDateTime timestamp, Channel channel, User sender) {
        this.id = id;
        this.content = content;
        this.timestamp = timestamp;
        this.channel = channel;
        this.sender = sender;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public Channel getChannel() {
        return channel;
    }

    public void setChannel(Channel channel) {
        this.channel = channel;
    }

    public User getSender() {
        return sender;
    }

    public void setSender(User sender) {
        this.sender = sender;
    }
}
