package com.smartcare.appointment.application;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@Data
public class AppointmentRequest {
    private UUID patientId;
    private UUID doctorId;
    private LocalDate appointmentDate;
    private LocalTime startTime;
}
