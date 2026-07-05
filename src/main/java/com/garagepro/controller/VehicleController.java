package com.garagepro.controller;

import com.garagepro.entity.Vehicle;
import com.garagepro.entity.Customer;
import com.garagepro.service.VehicleService;
import com.garagepro.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/vehicle")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    @Autowired
    private CustomerService customerService;

    @PostMapping("/save")
    public String saveVehicle(@ModelAttribute Vehicle vehicle,
                              Authentication auth) {

        Customer customer = customerService.findByEmail(auth.getName());

        vehicle.setCustomer(customer);

        vehicleService.saveVehicle(vehicle);

        return "redirect:/dashboard";
    }
}