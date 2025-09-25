package com.example.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "users")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    @Column(unique = true, nullable = false)
    private String email;
    private String password;
    private String avatarUrl; // URL to the user's avatar, null if not set
    private String firstName;
    private String lastName;
    private String role; // e.g., "USER", "ADMIN"
    private boolean isActive; // true if the user is active, false if deactivated
    private LocalDateTime createdAt; // ISO 8601 format
    private LocalDateTime updatedAt; // ISO 8601 format
    private String lastLogin; // ISO 8601 format, null if never logged in
    private String createdBy; // User ID of the creator, null if system created
    private String updatedBy; // User ID of the last updater, null if system updated
}
