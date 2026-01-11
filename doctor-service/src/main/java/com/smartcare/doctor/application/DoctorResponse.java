package com.smartcare.doctor.application;

import com.smartcare.doctor.domain.Specialization;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class DoctorResponse {
    private UUID id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private Specialization specialization;
    private String licenseNumber;
    private boolean isAvailable;
}
