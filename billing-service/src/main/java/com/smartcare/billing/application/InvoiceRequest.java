package com.smartcare.billing.application;

import lombok.Data;

import java.util.UUID;

@Data
public class InvoiceRequest {
    private UUID patientId;
    private UUID appointmentId;
    private Double totalAmount;
}
