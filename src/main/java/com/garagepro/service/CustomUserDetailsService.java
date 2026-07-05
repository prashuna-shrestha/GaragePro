package com.garagepro.service;

import com.garagepro.entity.Customer;
import com.garagepro.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private CustomerRepository repository;

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        Customer customer = repository.findByEmail(email);

        if (customer == null) {
            throw new UsernameNotFoundException("Customer not found");
        }

        return User.builder()
                .username(customer.getEmail())
                .password(customer.getPassword()) // BCrypt hash from DB
                .roles("USER")
                .build();
    }
}