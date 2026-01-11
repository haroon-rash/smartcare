package com.smartcare.billing.application;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class BillingConsumer {

    private final BillingService billingService;

    @KafkaListener(topics = "appointment-events", groupId = "billing-group")
    public void consumeAppointmentEvent(String message) {
        log.info("Billing Service received appointment event: {}", message);
        try {
            // Message format expected: "Appointment booked with ID: <UUID>"
            // In a real system, we would have a proper JSON event object.
            // For now, we manually extract ID or assume message *is* the ID or contains it.
            // Let's simplified parsing for demo:
            String[] parts = message.split(": ");
            if (parts.length > 1) {
                String appointmentIdStr = parts[1].trim();
                UUID appointmentId = UUID.fromString(appointmentIdStr);
                
                // Automating invoice creation (Mocking patient ID and Amount for demo)
                // In production, the event should contain PatientID and Fee.
                InvoiceRequest request = new InvoiceRequest();
                request.setAppointmentId(appointmentId);
                request.setPatientId(UUID.randomUUID()); // Placeholder
                request.setTotalAmount(50.0); // Standard Consultation Fee
                
                billingService.createInvoice(request);
                log.info("Automatically created invoice for appointment: {}", appointmentId);
            }
        } catch (Exception e) {
            log.error("Error processing billing event", e);
        }
    }
}
