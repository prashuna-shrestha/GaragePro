package com.garagepro.repository;

import com.garagepro.entity.ServiceRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServiceRequestRepository
        extends JpaRepository<ServiceRequest, Long> {

    List<ServiceRequest> findByCustomerId(Long customerId);

    List<ServiceRequest> findByMechanicId(Long mechanicId);

    List<ServiceRequest> findByStatus(String status);

    long countByStatus(String status);
}