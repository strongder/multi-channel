package com.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class ChannelAccount {

    @GeneratedValue(strategy = jakarta.persistence.GenerationType.UUID)
    @Id
    private String id;
    private String channelId;
    private String userId;
    private String name;
    private String accessToken;
    private String pageId;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
