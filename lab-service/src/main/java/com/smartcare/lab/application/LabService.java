package com.smartcare.lab.application;

import com.smartcare.lab.domain.LabTest;
import com.smartcare.lab.domain.TestRequest;
import com.smartcare.lab.domain.TestStatus;
import com.smartcare.lab.infrastructure.LabTestRepository;
import com.smartcare.lab.infrastructure.TestRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LabService {

    private final LabTestRepository labTestRepository;
    private final TestRequestRepository testRequestRepository;

    public LabTest createLabTest(LabTestRequest request) {
        LabTest labTest = LabTest.builder()
                .testName(request.getTestName())
                .description(request.getDescription())
                .price(request.getPrice())
                .build();
        return labTestRepository.save(labTest);
    }

    public List<LabTest> getAllLabTests() {
        return labTestRepository.findAll();
    }

    public TestRequestResponse orderTest(TestOrderRequest request) {
        TestRequest testRequest = TestRequest.builder()
                .patientId(request.getPatientId())
                .doctorId(request.getDoctorId())
                .testId(request.getTestId())
                .status(TestStatus.PENDING)
                .build();
        TestRequest saved = testRequestRepository.save(testRequest);
        return mapToResponse(saved);
    }

    public TestRequestResponse updateResult(UUID id, String result) {
        TestRequest testRequest = testRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Test request not found"));

        testRequest.setResult(result);
        testRequest.setStatus(TestStatus.COMPLETED);
        TestRequest updated = testRequestRepository.save(testRequest);
        return mapToResponse(updated);
    }

    public List<TestRequestResponse> getPatientTests(UUID patientId) {
        return testRequestRepository.findByPatientId(patientId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private TestRequestResponse mapToResponse(TestRequest request) {
        return TestRequestResponse.builder()
                .id(request.getId())
                .patientId(request.getPatientId())
                .doctorId(request.getDoctorId())
                .testId(request.getTestId())
                .status(request.getStatus())
                .result(request.getResult())
                .requestDate(request.getRequestDate())
                .build();
    }
}
