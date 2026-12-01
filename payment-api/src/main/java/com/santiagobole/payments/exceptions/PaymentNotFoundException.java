package com.santiagobole.payments.exceptions;

import java.util.UUID;

/*
 * Esta clase NO sabe nada de HTTP ni de 404: solo describe el problema
 * en términos del negocio. Traducirla a un 404 es trabajo de la capa web
 * (el futuro ApiExceptionHandler).
 */
public class PaymentNotFoundException extends RuntimeException {
    private final UUID paymentId;

    public PaymentNotFoundException(UUID paymentId) {
        super("Payment not found: " + paymentId);
        this.paymentId = paymentId;
    }

    public UUID getPaymentId() {
        return paymentId;
    }
}
