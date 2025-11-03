package com.finflow.accounts.dto;



import java.time.Instant;
import java.util.UUID;

public class MerchantDto {

    private UUID id;
    private String name;
    private Instant createdAt = Instant.now();

    public MerchantDto() {
    }

    public MerchantDto(UUID id, String name) {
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
