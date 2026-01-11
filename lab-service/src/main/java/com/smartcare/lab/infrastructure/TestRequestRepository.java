package com.smartcare.lab.infrastructure;

import com.smartcare.lab.domain.TestRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TestRequestRepository extends JpaRepository<TestRequest, UUID> {
    List<TestRequest> findByPatientId(UUID patientId);
}
