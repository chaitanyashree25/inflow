package com.finflow.accounts;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "merchant")
public class Merchant {

    @Id
    private UUID id;
    @Column(nullable = false,length = 120)
    private String name;
    @Column(name = "created_at", nullable = false)
    private Instant createdAt = Instant.now();

    public Merchant() {
    }

    public Merchant(UUID id, String name) {
        this.id = id;
        this.name = name;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
