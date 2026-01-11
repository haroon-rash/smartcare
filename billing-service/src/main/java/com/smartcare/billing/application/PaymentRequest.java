package com.smartcare.billing.application;

import com.smartcare.billing.domain.PaymentMethod;
import lombok.Data;

import java.util.UUID;

@Data
public class PaymentRequest {
    private Double amount;
    private PaymentMethod paymentMethod;
}
