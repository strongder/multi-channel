package com.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "conversations")
public class Conversation {

    @GeneratedValue(strategy = jakarta.persistence.GenerationType.UUID)
    @Id
    private String id;
    private String customerId;
    private String accountId;
    private LocalDateTime lastMessageAt;
    private String status;
}
