package com.smartcare.emr.application;

import com.smartcare.emr.domain.Consultation;
import com.smartcare.emr.infrastructure.EmrRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmrService {

    private final EmrRepository emrRepository;

    public ConsultationResponse createConsultation(ConsultationRequest request) {
        Consultation consultation = Consultation.builder()
                .appointmentId(request.getAppointmentId())
                .patientId(request.getPatientId())
                .doctorId(request.getDoctorId())
                .visitDate(request.getVisitDate())
                .diagnosis(request.getDiagnosis())
                .treatmentPlan(request.getTreatmentPlan())
                .notes(request.getNotes())
                .prescriptions(request.getPrescriptions())
                .build();

        Consultation saved = emrRepository.save(consultation);
        return mapToResponse(saved);
    }

    public List<ConsultationResponse> getPatientHistory(UUID patientId) {
        return emrRepository.findByPatientId(patientId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private ConsultationResponse mapToResponse(Consultation consultation) {
        return ConsultationResponse.builder()
                .id(consultation.getId())
                .appointmentId(consultation.getAppointmentId())
                .patientId(consultation.getPatientId())
                .doctorId(consultation.getDoctorId())
                .visitDate(consultation.getVisitDate())
                .diagnosis(consultation.getDiagnosis())
                .treatmentPlan(consultation.getTreatmentPlan())
                .notes(consultation.getNotes())
                .prescriptions(consultation.getPrescriptions())
                .build();
    }
}
