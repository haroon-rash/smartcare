package com.smartcare.reporting.interfaces;

import com.smartcare.reporting.application.ReportRequest;
import com.smartcare.reporting.application.ReportResponse;
import com.smartcare.reporting.application.ReportingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reporting")
@RequiredArgsConstructor
public class ReportingController {

    private final ReportingService reportingService;

    @PostMapping("/generate")
    public ResponseEntity<ReportResponse> generateReport(@RequestBody ReportRequest request) {
        return new ResponseEntity<>(reportingService.generateReport(request), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ReportResponse>> getAllReports() {
        return ResponseEntity.ok(reportingService.getAllReports());
    }
}
