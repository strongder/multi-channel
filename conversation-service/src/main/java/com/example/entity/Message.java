package com.example.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "messages")
public class Message {

    @GeneratedValue(strategy = jakarta.persistence.GenerationType.UUID)
    @Id
    private String id;
    @Column(name = "content", columnDefinition = "TEXT")
    private String content;
    private String conversationId;
    private String senderId; // "customer" or "agent"
    private String senderType; // "customer" or "agent"
    private String messageType; // "text", "image", "file", etc.
    private String status; // "sent", "delivered", "read", etc.

}
