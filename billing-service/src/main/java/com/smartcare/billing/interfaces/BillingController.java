package com.smartcare.billing.interfaces;

import com.smartcare.billing.application.BillingService;
import com.smartcare.billing.application.InvoiceRequest;
import com.smartcare.billing.application.InvoiceResponse;
import com.smartcare.billing.application.PaymentRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/billing")
@RequiredArgsConstructor
public class BillingController {

    private final BillingService billingService;

    @PostMapping("/invoices")
    public ResponseEntity<InvoiceResponse> createInvoice(@RequestBody InvoiceRequest request) {
        return new ResponseEntity<>(billingService.createInvoice(request), HttpStatus.CREATED);
    }

    @PostMapping("/payments/{invoiceId}")
    public ResponseEntity<Void> processPayment(@PathVariable UUID invoiceId, @RequestBody PaymentRequest request) {
        billingService.processPayment(invoiceId, request);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<InvoiceResponse>> getPatientInvoices(@PathVariable UUID patientId) {
        return ResponseEntity.ok(billingService.getPatientInvoices(patientId));
    }
}
