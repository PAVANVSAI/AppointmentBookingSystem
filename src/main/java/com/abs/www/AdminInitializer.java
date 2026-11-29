package com.abs.www;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.abs.www.Entity.Role;
import com.abs.www.Entity.User;
import com.abs.www.Repository.UserRepository;

@Component
public class AdminInitializer implements CommandLineRunner {

    private final UserRepository uR;
    private final PasswordEncoder pe;

    @Value("${ADMIN_EMAIL}")
    private String adminEmail;

    @Value("${ADMIN_PASSWORD}")
    private String adminPassword;

    public AdminInitializer(UserRepository uR, PasswordEncoder pe) {
        this.uR = uR;
        this.pe = pe;
    }

    @Override
    public void run(String... args) {
        if (uR.existsByEmail(adminEmail)) {
            return;
        }

        User user = new User();
        user.setEmail(adminEmail);
        user.setPassword(pe.encode(adminPassword));
        user.setRole(Role.ADMIN);
        user.setEnabled(true);

        uR.save(user);
    }
}