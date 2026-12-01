package com.santiagobole.payments.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public record CreatePaymentRequest(
        @NotNull @Positive Long amount,
        @NotNull @Pattern(regexp = "ARS") String currency
) {
}