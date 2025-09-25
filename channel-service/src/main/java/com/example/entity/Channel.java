package com.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Channel {

    @GeneratedValue(strategy = GenerationType.UUID)
    @Id
    private String id;
    private String name;
    private String description;
}
