package com.example.dto.response;

import jakarta.persistence.Column;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserResponse {
    private String id;
    @Column(unique = true, nullable = false)
    private String email;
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
