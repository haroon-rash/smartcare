package com.smartcare.billing.application;

import com.smartcare.billing.domain.InvoiceStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
public class InvoiceResponse {
    private UUID id;
    private UUID patientId;
    private UUID appointmentId;
    private Double totalAmount;
    private InvoiceStatus status;
    private LocalDate issueDate;
}
