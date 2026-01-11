package com.smartcare.reporting.application;

import com.smartcare.reporting.domain.Report;
import com.smartcare.reporting.infrastructure.ReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReportingService {

    private final ReportRepository reportRepository;

    public ReportResponse generateReport(ReportRequest request) {
        // In a real scenario, this would aggregate data from other services via Feign Clients
        String mockContent = "Generated report content for " + request.getReportType();

        Report report = Report.builder()
                .reportType(request.getReportType())
                .content(mockContent)
                .build();
        Report saved = reportRepository.save(report);
        return mapToResponse(saved);
    }

    public List<ReportResponse> getAllReports() {
        return reportRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private ReportResponse mapToResponse(Report report) {
        return ReportResponse.builder()
                .id(report.getId())
                .reportType(report.getReportType())
                .content(report.getContent())
                .generatedDate(report.getGeneratedDate())
                .build();
    }
}
