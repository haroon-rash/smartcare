package com.smartcare.reporting.application;

import com.smartcare.reporting.domain.ReportType;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class ReportResponse {
    private UUID id;
    private ReportType reportType;
    private String content;
    private LocalDateTime generatedDate;
}
