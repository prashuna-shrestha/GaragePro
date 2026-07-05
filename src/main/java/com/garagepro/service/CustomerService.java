package com.garagepro.service;

import com.garagepro.entity.Customer;

public interface CustomerService {

    Customer saveCustomer(Customer customer);

    Customer findByEmail(String email);
}