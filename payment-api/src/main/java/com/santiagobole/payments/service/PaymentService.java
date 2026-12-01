package com.santiagobole.payments.service;

import com.santiagobole.payments.exceptions.PaymentNotFoundException;
import com.santiagobole.payments.model.Payment;
import com.santiagobole.payments.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class PaymentService {
    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository= paymentRepository;
    }

    // Temporal: la tienda de prueba
    private static final UUID TEST_MERCHANT =
            UUID.fromString("00000000-0000-0000-0000-000000000001");

    public Payment create(long amount, String currency) {
        Payment payment = new Payment(amount, currency,TEST_MERCHANT);
        return paymentRepository.save(payment);
    }

    public Payment getById(UUID id){
        return paymentRepository.findByIdAndMerchantId(id, TEST_MERCHANT)
                .orElseThrow(() -> new PaymentNotFoundException(id));
    }
}