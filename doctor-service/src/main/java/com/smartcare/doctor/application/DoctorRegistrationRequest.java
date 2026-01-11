package com.smartcare.doctor.application;

import com.smartcare.doctor.domain.Specialization;
import lombok.Data;

@Data
public class DoctorRegistrationRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private Specialization specialization;
    private String licenseNumber;
}
