package com.garagepro.controller;

import com.garagepro.entity.Customer;
import com.garagepro.service.CustomerService;
import com.garagepro.service.VehicleService;
import com.garagepro.service.ServiceRequestService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Controller
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private VehicleService vehicleService;

    @Autowired
    private ServiceRequestService serviceRequestService;

    // ================= HOME =================
    @GetMapping("/")
    public String home() {
        return "index";
    }

    // ================= LOGIN =================
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // ================= REGISTER =================
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }


    // ================= REGISTER SAVE =================
    @PostMapping("/saveCustomer")
    public String saveCustomer(@Valid @ModelAttribute Customer customer,
                               BindingResult result) {

        if (result.hasErrors()) {
            return "register";
        }

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        customer.setPassword(encoder.encode(customer.getPassword()));

        customerService.saveCustomer(customer);

        return "redirect:/login";
    }
}