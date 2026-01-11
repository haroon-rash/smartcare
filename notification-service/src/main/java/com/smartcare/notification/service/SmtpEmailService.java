package com.smartcare.notification.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Service
@RequiredArgsConstructor
@Slf4j
public class SmtpEmailService implements EmailService {

    private final JavaMailSender javaMailSender;

    @Override
    public Mono<Void> sendEmail(String to, String subject, String body) {
        return Mono.fromRunnable(() -> {
            try {
                SimpleMailMessage message = new SimpleMailMessage();
                message.setTo(to);
                message.setSubject(subject);
                message.setText(body);
                // javaMailSender.send(message); // Commented out to avoid actual sending without config
                log.info("Sending email to: {}, Subject: {}", to, subject);
                log.info("Body: {}", body);
            } catch (Exception e) {
                log.error("Failed to send email to {}", to, e);
                throw new RuntimeException("Email sending failed", e);
            }
        }).subscribeOn(Schedulers.boundedElastic()).then();
    }
}
