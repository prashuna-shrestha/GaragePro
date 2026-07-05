package com.garagepro.controller;

import com.garagepro.entity.Mechanic;
import com.garagepro.entity.ServiceRequest;
import com.garagepro.repository.MechanicRepository;
import com.garagepro.repository.ServiceRequestRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
public class MechanicController {

    @Autowired
    private MechanicRepository mechanicRepository;

    @Autowired
    private ServiceRequestRepository serviceRequestRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ======================
    // LOGIN PAGE
    // ======================

    @GetMapping("/mechanic/login")
    public String loginPage() {
        return "mechanic/mechanic-login";
    }

    // ======================
    // LOGIN PROCESS
    // ======================

    @PostMapping("/mechanic/login")
    public String login(
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session) {

        Mechanic mechanic =
                mechanicRepository.findByEmail(email)
                        .orElse(null);

        if (mechanic != null &&
                passwordEncoder.matches(
                        password,
                        mechanic.getPassword())) {

            session.setAttribute(
                    "mechanicId",
                    mechanic.getId());

            return "redirect:/mechanic/dashboard";
        }

        return "redirect:/mechanic/login?error";
    }

    // ======================
    // DASHBOARD
    // ======================

    @GetMapping("/mechanic/dashboard")
    public String dashboard(
            HttpSession session,
            Model model) {

        Long mechanicId =
                (Long) session.getAttribute("mechanicId");

        if (mechanicId == null) {
            return "redirect:/mechanic/login";
        }

        Mechanic mechanic =
                mechanicRepository.findById(mechanicId)
                        .orElse(null);

        List<ServiceRequest> services =
                serviceRequestRepository
                        .findByMechanicId(mechanicId);

        model.addAttribute("mechanic", mechanic);
        model.addAttribute("services", services);

        return "mechanic/dashboard";
    }

    // ======================
    // UPDATE STATUS
    // ======================

   @PostMapping("/mechanic/update")
public String updateService(
        @RequestParam Long serviceId,
        @RequestParam String status,
        @RequestParam(required = false) String remarks) {

    ServiceRequest service =
            serviceRequestRepository.findById(serviceId).orElse(null);

    if (service != null) {

        service.setStatus(status);

        if (remarks != null) {
            service.setRemarks(remarks);
        }

        if ("COMPLETED".equals(status)) {
            service.setCompletedDate(LocalDate.now());
        }

        serviceRequestRepository.save(service);
    }

    return "redirect:/mechanic/dashboard";
}

    // ======================
    // LOGOUT
    // ======================

    @GetMapping("/mechanic/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/mechanic/login";
    }
}