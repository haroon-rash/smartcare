package com.smartcare.reporting.application;

import com.smartcare.reporting.domain.ReportType;
import lombok.Data;

@Data
public class ReportRequest {
    private ReportType reportType;
    private String parameters; // Optional JSON params
}
