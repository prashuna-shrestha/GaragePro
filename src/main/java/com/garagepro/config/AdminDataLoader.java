package com.garagepro.config;

import com.garagepro.entity.Admin;
import com.garagepro.repository.AdminRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminDataLoader implements CommandLineRunner {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminDataLoader(AdminRepository adminRepository,
                           PasswordEncoder passwordEncoder) {
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {

        String email = "admin@gmail.com";

        // check if admin already exists
        if (adminRepository.findByEmail(email).isEmpty()) {

            Admin admin = new Admin();
            admin.setEmail(email);

            // 🔐 BCrypt password
            admin.setPassword(passwordEncoder.encode("admin123"));

            adminRepository.save(admin);

            System.out.println(" Admin Created!");
        }
    }
}