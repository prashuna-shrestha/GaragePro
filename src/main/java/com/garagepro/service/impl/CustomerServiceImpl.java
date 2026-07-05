package com.garagepro.service.impl;

import com.garagepro.entity.Customer;
import com.garagepro.repository.CustomerRepository;
import com.garagepro.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository repository;

    @Override
    public Customer saveCustomer(Customer customer) {
        return repository.save(customer);
    }

    @Override
    public Customer findByEmail(String email) {
        return repository.findByEmail(email);
    }
}