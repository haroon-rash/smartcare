package com.smartcare.lab.application;

import lombok.Data;

import java.util.UUID;

@Data
public class TestOrderRequest {
    private UUID patientId;
    private UUID doctorId;
    private UUID testId;
}
