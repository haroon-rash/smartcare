package com.smartcare.pharmacy.application;

import lombok.Data;

import java.time.LocalDate;

@Data
public class MedicineRequest {
    private String name;
    private String manufacturer;
    private Integer stockQuantity;
    private Double price;
    private LocalDate expiryDate;
}
