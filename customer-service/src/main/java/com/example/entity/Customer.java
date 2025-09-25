package com.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Customer {

    @GeneratedValue(strategy = jakarta.persistence.GenerationType.UUID)
    @Id
    private String id;
    private String externalId;
    private String channelAccountId;
    private String channelId;
    private String name;
    private String avatarUrl;
    private Object extraInfo;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
