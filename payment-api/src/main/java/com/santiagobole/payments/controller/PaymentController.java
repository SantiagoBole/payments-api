package com.santiagobole.payments.controller;

import com.santiagobole.payments.dto.CreatePaymentRequest;
import com.santiagobole.payments.dto.PaymentResponse;
import com.santiagobole.payments.model.Payment;
import com.santiagobole.payments.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping("/{id}")
    public PaymentResponse getSpecificId(@PathVariable UUID id){
        Payment payment = paymentService.getById(id);
        return PaymentResponse.from(payment);
     }

    @PostMapping
    public ResponseEntity<PaymentResponse> create(@Valid @RequestBody CreatePaymentRequest request) {
        Payment payment = paymentService.create(request.amount(), request.currency());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(PaymentResponse.from(payment));
    }
}