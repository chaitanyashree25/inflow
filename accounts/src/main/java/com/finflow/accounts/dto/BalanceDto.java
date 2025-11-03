package com.finflow.accounts.dto;

import jakarta.persistence.Column;

import java.time.Instant;
import java.util.UUID;

public class BalanceDto {

    private UUID merchantId;
    private long amountMinor;
    private Instant updatedAt = Instant.now();

    public BalanceDto() {
    }

    public BalanceDto(UUID merchantId,long amountMinor) {
        this.amountMinor = amountMinor;
    }

    public UUID getMerchantId() {
        return merchantId;
    }

    public long getAmountMinor() {
        return amountMinor;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
