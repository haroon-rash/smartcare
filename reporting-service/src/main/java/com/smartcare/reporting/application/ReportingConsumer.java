package com.smartcare.reporting.application;

import com.smartcare.reporting.domain.Report;
import com.smartcare.reporting.domain.ReportType;
import com.smartcare.reporting.infrastructure.ReportRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@Slf4j
@RequiredArgsConstructor
public class ReportingConsumer {

    private final ReportRepository reportRepository;

    @KafkaListener(topics = "appointment-events", groupId = "reporting-group")
    public void consumeAppointmentEvent(String message) {
        log.info("Reporting Service received appointment event: {}", message);
        
        // In a real world, we would parse JSON to get DoctorID, PatientID etc.
        // For this refactoring, we will create a 'Log Report' for every appointment.
        
        Report report = Report.builder()
                .reportType(ReportType.valueOf("APPOINTMENT_LOG"))
                .content("Appointment Event Received: " + message)
                .generatedDate(LocalDateTime.now())
                .build();
        
        reportRepository.save(report);
        log.info("Saved appointment log report.");
    }
}
