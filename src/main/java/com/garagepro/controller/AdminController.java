package com.garagepro.controller;

import com.garagepro.entity.Admin;
import com.garagepro.entity.Customer;
import com.garagepro.entity.Vehicle;
import com.garagepro.entity.ServiceRequest;
import com.garagepro.entity.Mechanic;

import com.garagepro.repository.AdminRepository;
import com.garagepro.repository.CustomerRepository;
import com.garagepro.repository.VehicleRepository;
import com.garagepro.repository.ServiceRequestRepository;
import com.garagepro.repository.MechanicRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
public class AdminController {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private ServiceRequestRepository serviceRequestRepository;

    @Autowired
    private MechanicRepository mechanicRepository;

    // =========================
    // ADMIN LOGIN
    // =========================

    @GetMapping("/admin/login")
    public String adminLogin() {
        return "admin/admin-login";
    }

    @PostMapping("/admin/login")
    public String processAdminLogin(
            @RequestParam String username,
            @RequestParam String password) {

        Optional<Admin> adminOptional =
                adminRepository.findByEmail(username);

        if (adminOptional.isPresent()) {

            Admin admin = adminOptional.get();

            if (passwordEncoder.matches(password, admin.getPassword())) {
                return "redirect:/admin/dashboard";
            }
        }

        return "redirect:/admin/login?error";
    }

    // =========================
    // ADMIN LOGOUT
    // =========================

    @GetMapping("/admin/logout")
    public String adminLogout() {
        return "redirect:/admin/login";
    }

    // =========================
    // ADMIN DASHBOARD
    // =========================

    @GetMapping("/admin/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("customerCount", customerRepository.count());
        model.addAttribute("vehicleCount", vehicleRepository.count());
        model.addAttribute("pendingCount",
                serviceRequestRepository.countByStatus("PENDING"));

        model.addAttribute("mechanicCount", mechanicRepository.count());

        model.addAttribute("customers", customerRepository.findAll());
        model.addAttribute("vehicles", vehicleRepository.findAll());
        model.addAttribute("services", serviceRequestRepository.findAll());

        return "admin/admin-dashboard";
    }

    // =========================
    // CUSTOMERS
    // =========================

    @GetMapping("/admin/customers")
    public String customersPage(Model model) {
        model.addAttribute("customers", customerRepository.findAll());
        return "admin/customers";
    }

    @GetMapping("/admin/customers/{id}")
    public String customerDetails(@PathVariable Long id, Model model) {

        Customer customer = customerRepository.findById(id).orElse(null);

        List<Vehicle> vehicles = vehicleRepository.findByCustomerId(id);

        List<ServiceRequest> services =
                serviceRequestRepository.findByCustomerId(id);

        model.addAttribute("customer", customer);
        model.addAttribute("vehicles", vehicles);
        model.addAttribute("services", services);

        return "admin/customer-details";
    }

    @PostMapping("/admin/customers/update")
    public String updateCustomer(@ModelAttribute Customer customer) {

        Customer existing = customerRepository.findById(customer.getId()).orElse(null);

        if (existing != null) {
            existing.setName(customer.getName());
            existing.setEmail(customer.getEmail());
            existing.setPhone(customer.getPhone());
            existing.setAddress(customer.getAddress());

            customerRepository.save(existing);
        }

        return "redirect:/admin/customers";
    }

    // =========================
    // MECHANICS PAGE
    // =========================

    @GetMapping("/admin/mechanics")
    public String mechanicsPage(Model model) {
        model.addAttribute("mechanics", mechanicRepository.findAll());
        return "admin/mechanics";
    }

    @PostMapping("/admin/mechanics/save")
    public String saveMechanic(@ModelAttribute Mechanic mechanic) {

        mechanic.setPassword(
                passwordEncoder.encode(
                        mechanic.getPassword()
                )
        );

        mechanicRepository.save(mechanic);

        return "redirect:/admin/mechanics";
    }

    // ✅ FIXED DELETE (ONLY ONE METHOD NOW)
    @GetMapping("/admin/mechanics/delete/{id}")
    public String deleteMechanic(@PathVariable Long id) {

        Mechanic mechanic =
                mechanicRepository.findById(id).orElse(null);

        if (mechanic != null) {

            List<ServiceRequest> services =
                    serviceRequestRepository.findByMechanicId(id);

            for (ServiceRequest s : services) {
                s.setMechanic(null);
                s.setMechanicName(null);
                serviceRequestRepository.save(s);
            }

            mechanicRepository.delete(mechanic);
        }

        return "redirect:/admin/mechanics";
    }

    // =========================
    // SERVICES
    // =========================

    @GetMapping("/admin/services")
    public String serviceRequestsPage(Model model) {
        model.addAttribute("services", serviceRequestRepository.findAll());
        model.addAttribute("mechanics", mechanicRepository.findAll());
        return "admin/services";
    }

    @PostMapping("/admin/services/assign")
    public String assignMechanic(
            @RequestParam Long serviceId,
            @RequestParam Long mechanicId) {

        ServiceRequest service =
                serviceRequestRepository.findById(serviceId).orElse(null);

        Mechanic mechanic =
                mechanicRepository.findById(mechanicId).orElse(null);

        if (service != null && mechanic != null) {

            service.setMechanic(mechanic);
            service.setMechanicName(mechanic.getName());
            service.setStatus("ASSIGNED");

            serviceRequestRepository.save(service);
        }

        return "redirect:/admin/services";
    }

    @GetMapping("/admin/reports")
public String reportsPage(Model model) {

    List<ServiceRequest> completedServices =
            serviceRequestRepository.findByStatus("COMPLETED");

    model.addAttribute("services", completedServices);

    return "admin/reports";
}

}