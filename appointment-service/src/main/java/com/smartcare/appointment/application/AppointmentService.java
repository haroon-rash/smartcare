package com.smartcare.appointment.application;

import com.smartcare.appointment.domain.Appointment;
import com.smartcare.appointment.domain.AppointmentStatus;
import com.smartcare.appointment.infrastructure.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import com.smartcare.appointment.infrastructure.clients.DoctorClient;
import com.smartcare.appointment.infrastructure.clients.PatientClient;
import feign.FeignException;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientClient patientClient;
    private final DoctorClient doctorClient;
    private final KafkaTemplate<String, String> kafkaTemplate;

    public AppointmentResponse bookAppointment(AppointmentRequest request) {
        try {
            doctorClient.getDoctor(request.getDoctorId());
        } catch (FeignException.NotFound e) {
            throw new RuntimeException("Doctor not found with ID: " + request.getDoctorId());
        } catch (Exception e) {
            throw new RuntimeException("Error communicating with Doctor Service");
        }

        try {
            patientClient.getPatient(request.getPatientId());
        } catch (FeignException.NotFound e) {
            throw new RuntimeException("Patient not found with ID: " + request.getPatientId());
        } catch (Exception e) {
            throw new RuntimeException("Error communicating with Patient Service");
        }

        Appointment appointment = Appointment.builder()
                .patientId(request.getPatientId())
                .doctorId(request.getDoctorId())
                .appointmentDate(request.getAppointmentDate())
                .startTime(request.getStartTime())
                .status(AppointmentStatus.SCHEDULED)
                .build();

        Appointment savedAppointment = appointmentRepository.save(appointment);

        // Publish event to Kafka
        String message = "Appointment booked with ID: " + savedAppointment.getId();
        kafkaTemplate.send("appointment-events", message);

        return mapToResponse(savedAppointment);
    }

    public List<AppointmentResponse> getAppointmentsByDoctor(UUID doctorId) {
        return appointmentRepository.findByDoctorId(doctorId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<AppointmentResponse> getAppointmentsByPatient(UUID patientId) {
        return appointmentRepository.findByPatientId(patientId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private AppointmentResponse mapToResponse(Appointment appointment) {
        return AppointmentResponse.builder()
                .id(appointment.getId())
                .patientId(appointment.getPatientId())
                .doctorId(appointment.getDoctorId())
                .appointmentDate(appointment.getAppointmentDate())
                .startTime(appointment.getStartTime())
                .status(appointment.getStatus())
                .build();
    }
}
