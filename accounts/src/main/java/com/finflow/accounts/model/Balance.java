package com.finflow.accounts.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "balance")
public class Balance {

    @Id
    private UUID merchantId;
    @Column(nullable = false)
    private long amountMinor;
    private Instant updatedAt = Instant.now();

    public Balance() {
    }

    public Balance(UUID merchantId, long amountMinor, Instant updatedAt) {
        this.merchantId = merchantId;
        this.amountMinor = amountMinor;
        this.updatedAt = updatedAt;
    }

    public UUID getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(UUID merchantId) {
        this.merchantId = merchantId;
    }

    public long getAmountMinor() {
        return amountMinor;
    }

    public void setAmountMinor(long amountMinor) {
        this.amountMinor = amountMinor;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = Instant.now();
    }
}
