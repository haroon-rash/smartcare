package com.smartcare.patient.application;

import com.smartcare.patient.domain.Address;
import com.smartcare.patient.domain.Gender;
import lombok.Data;

import java.time.LocalDate;

@Data
public class PatientRegistrationRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private LocalDate dateOfBirth;
    private Gender gender;
    private Address address;
}
