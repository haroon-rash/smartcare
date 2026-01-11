package com.smartcare.lab.application;

import lombok.Data;

@Data
public class LabTestRequest {
    private String testName;
    private String description;
    private Double price;
}
