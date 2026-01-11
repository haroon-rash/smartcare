package com.smartcare.pharmacy.application;

import com.smartcare.pharmacy.domain.Medicine;
import com.smartcare.pharmacy.infrastructure.MedicineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PharmacyService {

    private final MedicineRepository medicineRepository;

    public MedicineResponse addMedicine(MedicineRequest request) {
        Medicine medicine = Medicine.builder()
                .name(request.getName())
                .manufacturer(request.getManufacturer())
                .stockQuantity(request.getStockQuantity())
                .price(request.getPrice())
                .expiryDate(request.getExpiryDate())
                .build();

        Medicine saved = medicineRepository.save(medicine);
        return mapToResponse(saved);
    }

    public List<MedicineResponse> getAllMedicines() {
        return medicineRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public MedicineResponse dispenseMedicine(UUID id, int quantity) {
        Medicine medicine = medicineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medicine not found"));

        if (medicine.getStockQuantity() < quantity) {
            throw new RuntimeException("Insufficient stock");
        }

        medicine.setStockQuantity(medicine.getStockQuantity() - quantity);
        Medicine updated = medicineRepository.save(medicine);
        return mapToResponse(updated);
    }

    private MedicineResponse mapToResponse(Medicine medicine) {
        return MedicineResponse.builder()
                .id(medicine.getId())
                .name(medicine.getName())
                .manufacturer(medicine.getManufacturer())
                .stockQuantity(medicine.getStockQuantity())
                .price(medicine.getPrice())
                .expiryDate(medicine.getExpiryDate())
                .build();
    }
}
