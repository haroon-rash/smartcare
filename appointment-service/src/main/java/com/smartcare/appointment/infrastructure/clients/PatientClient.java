package com.smartcare.appointment.infrastructure.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.UUID;

@FeignClient(name = "patient-service")
public interface PatientClient {

    // Helper DTO to just check existence or get ID
    @GetMapping("/api/patients/{id}")
    Object getPatient(@PathVariable("id") UUID id);
}
