package com.santiagobole.payments.model;
//Payment status is enum, because it can not be any other from this options
public enum PaymentStatus {
    CREATED,
    PROCESSING,
    SUCCEEDED,
    FAILED,
    CANCELED
}
