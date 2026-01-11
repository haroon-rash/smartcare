package com.smartcare.lab.interfaces;

import com.smartcare.lab.application.LabService;
import com.smartcare.lab.application.LabTestRequest;
import com.smartcare.lab.application.TestOrderRequest;
import com.smartcare.lab.application.TestRequestResponse;
import com.smartcare.lab.domain.LabTest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/lab")
@RequiredArgsConstructor
public class LabController {

    private final LabService labService;

    @PostMapping("/tests")
    public ResponseEntity<LabTest> createLabTest(@RequestBody LabTestRequest request) {
        return new ResponseEntity<>(labService.createLabTest(request), HttpStatus.CREATED);
    }

    @GetMapping("/tests")
    public ResponseEntity<List<LabTest>> getAllLabTests() {
        return ResponseEntity.ok(labService.getAllLabTests());
    }

    @PostMapping("/order")
    public ResponseEntity<TestRequestResponse> orderTest(@RequestBody TestOrderRequest request) {
        return new ResponseEntity<>(labService.orderTest(request), HttpStatus.CREATED);
    }

    @PutMapping("/result/{id}")
    public ResponseEntity<TestRequestResponse> updateResult(@PathVariable UUID id, @RequestBody String result) {
        return ResponseEntity.ok(labService.updateResult(id, result));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<TestRequestResponse>> getPatientTests(@PathVariable UUID patientId) {
        return ResponseEntity.ok(labService.getPatientTests(patientId));
    }
}
