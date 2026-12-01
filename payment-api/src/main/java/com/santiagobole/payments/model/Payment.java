package com.santiagobole.payments.model;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "payments")
public class Payment {

    @Column(name = "merchant_id")
    private UUID merchantId;
    @Version
    private Long version;
    @Column(name = "created_at")
    private Instant createdAt;
    private Long amount;
    @Id
    private UUID id;
    private String currency;
    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    public Payment(Long amount, String currency, UUID merchantId){
        this.id = UUID.randomUUID();
        this.merchantId = merchantId;
        this.amount = amount;
        this.currency = currency;
        this.status = PaymentStatus.CREATED;
        this.createdAt = Instant.now();
    }

    public UUID getId() {
        return id;
    }

    public long getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public PaymentStatus getStatus() {
        return status;
    }
}
