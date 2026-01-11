package com.smartcare.billing.application;

import com.smartcare.billing.domain.*;
import com.smartcare.billing.infrastructure.InvoiceRepository;
import com.smartcare.billing.infrastructure.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BillingService {

    private final InvoiceRepository invoiceRepository;
    private final PaymentRepository paymentRepository;

    public InvoiceResponse createInvoice(InvoiceRequest request) {
        Invoice invoice = Invoice.builder()
                .patientId(request.getPatientId())
                .appointmentId(request.getAppointmentId())
                .totalAmount(request.getTotalAmount())
                .status(InvoiceStatus.UNPAID)
                .build();
        Invoice saved = invoiceRepository.save(invoice);
        return mapToResponse(saved);
    }

    public void processPayment(UUID invoiceId, PaymentRequest request) {
        Invoice invoice = invoiceRepository.findById(invoiceId)
                .orElseThrow(() -> new RuntimeException("Invoice not found"));

        Payment payment = Payment.builder()
                .invoiceId(invoiceId)
                .amount(request.getAmount())
                .paymentMethod(request.getPaymentMethod())
                .build();
        paymentRepository.save(payment);

        if (request.getAmount() >= invoice.getTotalAmount()) {
            invoice.setStatus(InvoiceStatus.PAID);
            invoiceRepository.save(invoice);
        }
    }

    public List<InvoiceResponse> getPatientInvoices(UUID patientId) {
        return invoiceRepository.findByPatientId(patientId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private InvoiceResponse mapToResponse(Invoice invoice) {
        return InvoiceResponse.builder()
                .id(invoice.getId())
                .patientId(invoice.getPatientId())
                .appointmentId(invoice.getAppointmentId())
                .totalAmount(invoice.getTotalAmount())
                .status(invoice.getStatus())
                .issueDate(invoice.getIssueDate())
                .build();
    }
}
