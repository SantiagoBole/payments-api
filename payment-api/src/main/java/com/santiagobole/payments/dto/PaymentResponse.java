package com.santiagobole.payments.dto;

import com.santiagobole.payments.model.Payment;
import com.santiagobole.payments.model.PaymentStatus;

import java.util.UUID;

public record PaymentResponse(
        UUID id, String currency, Long amount, PaymentStatus status
) {
    public static PaymentResponse from(Payment payment) {
        return new PaymentResponse(
                payment.getId(),
                payment.getCurrency(),
                payment.getAmount(),
                payment.getStatus()
        );
    }
}
