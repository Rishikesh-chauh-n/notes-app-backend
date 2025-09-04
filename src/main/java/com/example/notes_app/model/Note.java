package com.example.notes_app.model;


import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
import java.time.Instant;



@Entity
public class Note {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String content;

    @Column(unique = true, updatable = false, nullable = false)
    private String publicId;

    private Instant createdAt = Instant.now();

    // Auto-generate publicId when creating a note
    @PrePersist
    public void generatePublicId() {
        this.publicId = UUID.randomUUID().toString();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
    }
    public String getPublicId() {
        return publicId;
    }
    public Instant getCreatedAt() {
        return createdAt;
    }
}