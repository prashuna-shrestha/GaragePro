package com.garagepro.service.impl;

import com.garagepro.entity.ServiceRequest;
import com.garagepro.repository.ServiceRequestRepository;
import com.garagepro.service.ServiceRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceRequestServiceImpl implements ServiceRequestService {

    @Autowired
    private ServiceRequestRepository repo;

    @Override
    public ServiceRequest save(ServiceRequest request) {
        return repo.save(request);
    }

    @Override
    public List<ServiceRequest> getByCustomer(Long customerId) {
        return repo.findByCustomerId(customerId);
    }
}