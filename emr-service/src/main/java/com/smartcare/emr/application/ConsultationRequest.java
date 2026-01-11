package com.smartcare.emr.application;

import com.smartcare.emr.domain.Prescription;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Data
public class ConsultationRequest {
    private UUID appointmentId;
    private UUID patientId;
    private UUID doctorId;
    private LocalDate visitDate;
    private String diagnosis;
    private String treatmentPlan;
    private String notes;
    private List<Prescription> prescriptions;
}
