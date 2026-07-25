package com.travelPortal.controllers;

import com.travelPortal.entities.Admin;
import com.travelPortal.repos.AdminRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/seed")
@RequiredArgsConstructor
public class SeedController {

    private final AdminRepo repository;

    private final PasswordEncoder encoder;

//    @GetMapping
//    public String create(){
//
//        Admin admin =
//
//                Admin.builder()
//
//                        .email(
//                                "admin@gmail.com"
//                        )
//
//                        .username(
//                                "admin"
//                        )
//
//                        .password(
//
//                                encoder.encode(
//                                        "admin123"
//                                )
//                        )
//
//                        .build();
//
//        repository.save(
//                admin
//        );
//
//        return "created";
//    }
}
