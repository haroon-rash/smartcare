package com.smartcare.emr.infrastructure;

import com.smartcare.emr.domain.Consultation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface EmrRepository extends JpaRepository<Consultation, UUID> {
    List<Consultation> findByPatientId(UUID patientId);
    List<Consultation> findByDoctorId(UUID doctorId);
}
