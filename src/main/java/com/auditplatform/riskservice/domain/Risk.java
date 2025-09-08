package com.auditplatform.riskservice.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "risks")
public class Risk {

    @Id
    private UUID id;

    @Column(nullable = false)
    private String name;

    private Integer score;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    public Risk() {
        this.id = UUID.randomUUID();
        this.createdAt = Instant.now();
    }

    public Risk(String name, Integer score) {
        this();
        this.name = name;
        this.score = score;
    }

    // getters and setters

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
