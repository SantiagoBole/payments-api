package com.santiagobole.payments.dto;

import com.santiagobole.payments.model.Payment;
import com.santiagobole.payments.model.PaymentStatus;

import java.util.UUID;

public record PaymentResponse(
        UUID id, long amount, String currency, PaymentStatus status
) {
    public PaymentStatus getStatus() {
        return status;
    }

    public static PaymentResponse from(Payment payment) {
        return new PaymentResponse(
                payment.getId(),
                payment.getAmount(),
                payment.getCurrency(),
                payment.getStatus()
        );
    }
}
