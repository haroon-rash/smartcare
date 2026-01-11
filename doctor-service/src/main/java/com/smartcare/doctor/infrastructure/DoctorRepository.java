package com.smartcare.doctor.infrastructure;

import com.smartcare.doctor.domain.Doctor;
import com.smartcare.doctor.domain.Specialization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, UUID> {
    List<Doctor> findBySpecialization(Specialization specialization);
}
