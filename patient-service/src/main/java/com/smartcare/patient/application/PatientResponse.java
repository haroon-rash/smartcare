package com.smartcare.patient.application;

import com.smartcare.patient.domain.Address;
import com.smartcare.patient.domain.Gender;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
public class PatientResponse {
    private UUID id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private LocalDate dateOfBirth;
    private Gender gender;
    private Address address;
    private LocalDate registrationDate;
}
