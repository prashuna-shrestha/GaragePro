package com.garagepro.controller;

import com.garagepro.entity.Customer;
import com.garagepro.entity.ServiceRequest;
import com.garagepro.service.CustomerService;
import com.garagepro.service.ServiceRequestService;
import com.garagepro.service.VehicleService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;
import java.util.List;
import com.garagepro.entity.Vehicle;

@Controller
public class DashboardController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private VehicleService vehicleService;

    @Autowired
    private ServiceRequestService serviceRequestService;

    @GetMapping("/dashboard")
    public String dashboard(Model model, Principal principal) {

        String email = principal.getName();

        Customer customer = customerService.findByEmail(email);

        if (customer == null) {
            throw new RuntimeException("Customer not found");
        }

        List<ServiceRequest> services =
                serviceRequestService.getByCustomer(customer.getId());

        model.addAttribute("customer", customer);
        List<Vehicle> vehicles =
        vehicleService.getVehiclesByCustomer(customer.getId());

System.out.println("===== VEHICLES =====");

for (Vehicle v : vehicles) {
    System.out.println(
            v.getId() + " "
            + v.getVehicleType() + " "
            + v.getPlateNumber());
}

model.addAttribute("vehicles", vehicles);
        model.addAttribute("services", services);

        return "UserDashboard";
    }
}