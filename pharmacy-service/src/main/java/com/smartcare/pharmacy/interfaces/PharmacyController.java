package com.smartcare.pharmacy.interfaces;

import com.smartcare.pharmacy.application.MedicineRequest;
import com.smartcare.pharmacy.application.MedicineResponse;
import com.smartcare.pharmacy.application.PharmacyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/pharmacy")
@RequiredArgsConstructor
public class PharmacyController {

    private final PharmacyService pharmacyService;

    @PostMapping("/medicines")
    public ResponseEntity<MedicineResponse> addMedicine(@RequestBody MedicineRequest request) {
        return new ResponseEntity<>(pharmacyService.addMedicine(request), HttpStatus.CREATED);
    }

    @GetMapping("/medicines")
    public ResponseEntity<List<MedicineResponse>> getAllMedicines() {
        return ResponseEntity.ok(pharmacyService.getAllMedicines());
    }

    @PostMapping("/dispense/{id}")
    public ResponseEntity<MedicineResponse> dispenseMedicine(@PathVariable UUID id, @RequestParam int quantity) {
        return ResponseEntity.ok(pharmacyService.dispenseMedicine(id, quantity));
    }
}
