package com.smartcare.lab.application;

import com.smartcare.lab.domain.TestStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class TestRequestResponse {
    private UUID id;
    private UUID patientId;
    private UUID doctorId;
    private UUID testId;
    private TestStatus status;
    private String result;
    private LocalDateTime requestDate;
}
