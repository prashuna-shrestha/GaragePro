package com.garagepro.controller;

import com.garagepro.entity.ServiceRequest;
import com.garagepro.entity.Customer;
import com.garagepro.entity.Vehicle;
import com.garagepro.service.ServiceRequestService;
import com.garagepro.service.VehicleService;
import com.garagepro.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/service")
public class ServiceRequestController {

    @Autowired
    private ServiceRequestService serviceRequestService;

    @Autowired
    private VehicleService vehicleService;

    @Autowired
    private CustomerService customerService;

    @PostMapping("/save")
    public String saveService(@ModelAttribute ServiceRequest request,
                              Authentication auth) {

        try {

            System.out.println("===== SERVICE REQUEST =====");
            System.out.println("Issue: " + request.getIssue());
            System.out.println("Description: " + request.getProblemDescription());
            System.out.println("Date: " + request.getRequestDate());

            Customer customer =
                    customerService.findByEmail(auth.getName());

            request.setCustomer(customer);

            if (request.getVehicle() == null) {
                System.out.println("Vehicle is NULL");
                return "redirect:/userDashboard";
            }

            Long vehicleId = request.getVehicle().getId();

            System.out.println("Vehicle ID: " + vehicleId);

            Vehicle vehicle =
                    vehicleService.getVehicleById(vehicleId);

            request.setVehicle(vehicle);

            request.setStatus("PENDING");

            serviceRequestService.save(request);

            System.out.println("SERVICE SAVED SUCCESSFULLY");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "redirect:/dashboard";
    }
}