package com.zynkspace.repository;

import com.zynkspace.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for Message entity
 */
@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {
    
    /**
     * Find all messages by channel ID, ordered by timestamp ascending
     */
    List<Message> findByChannelIdOrderByTimestampAsc(Long channelId);
}
