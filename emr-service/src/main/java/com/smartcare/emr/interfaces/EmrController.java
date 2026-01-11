package com.smartcare.emr.interfaces;

import com.smartcare.emr.application.ConsultationRequest;
import com.smartcare.emr.application.ConsultationResponse;
import com.smartcare.emr.application.EmrService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/emr")
@RequiredArgsConstructor
public class EmrController {

    private final EmrService emrService;

    @PostMapping
    public ResponseEntity<ConsultationResponse> createConsultation(@RequestBody ConsultationRequest request) {
        return new ResponseEntity<>(emrService.createConsultation(request), HttpStatus.CREATED);
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<ConsultationResponse>> getPatientHistory(@PathVariable UUID patientId) {
        return ResponseEntity.ok(emrService.getPatientHistory(patientId));
    }
}
