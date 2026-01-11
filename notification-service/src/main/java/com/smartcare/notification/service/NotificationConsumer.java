package com.smartcare.notification.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class NotificationConsumer {

    private final EmailService emailService;

    @KafkaListener(topics = "appointment-events", groupId = "notification-group")
    public void consumeAppointmentEvent(String message) {
        log.info("Received appointment event: {}", message);
        

        String mockEmail = "user@example.com";
        String subject = "Appointment Confirmation";
        
        emailService.sendEmail(mockEmail, subject, message)
                .subscribe(
                        null,
                        error -> log.error("Error sending notification email", error),
                        () -> log.info("Notification email sent successfully")
                );
    }
}
