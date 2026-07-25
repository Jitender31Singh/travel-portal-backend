package com.travelPortal.components;

import com.travelPortal.entities.Admin;
import com.travelPortal.repos.AdminRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class AdminSeeder implements CommandLineRunner {

    private final AdminRepo repository;
    private final PasswordEncoder encoder;

    @Override
    public void run(String... args) {

        boolean adminExists = repository.existsByEmail(("admin1@gmail.com"));

        if (!adminExists) {

            Admin admin = Admin.builder()
                    .username("admin")
                    .email("admin1@gmail.com")
                    .password(encoder.encode("StrongPassword@123"))
                    .enabled(true)
                    .createdAt(LocalDateTime.now())
                    .build();

            repository.save(admin);

            System.out.println("✅ Default admin created");
        } else {
            System.out.println("ℹ️ Admin already exists");
        }
    }
}
