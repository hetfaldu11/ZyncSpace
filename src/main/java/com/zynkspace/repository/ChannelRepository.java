package com.zynkspace.repository;

import com.zynkspace.entity.Channel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for Channel entity
 */
@Repository
public interface ChannelRepository extends JpaRepository<Channel, Long> {
    
    /**
     * Find all channels by project ID
     */
    List<Channel> findByProjectId(Long projectId);
}
