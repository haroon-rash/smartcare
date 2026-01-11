package com.smartcare.pharmacy.application;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
public class MedicineResponse {
    private UUID id;
    private String name;
    private String manufacturer;
    private Integer stockQuantity;
    private Double price;
    private LocalDate expiryDate;
}
