package com.garagepro.service;

import com.garagepro.entity.ServiceRequest;
import java.util.List;

public interface ServiceRequestService {

    ServiceRequest save(ServiceRequest request);

    List<ServiceRequest> getByCustomer(Long customerId);
}