package com.smartcare.appointment.application;

import com.smartcare.appointment.domain.AppointmentStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@Data
@Builder
public class AppointmentResponse {
    private UUID id;
    private UUID patientId;
    private UUID doctorId;
    private LocalDate appointmentDate;
    private LocalTime startTime;
    private AppointmentStatus status;
}
