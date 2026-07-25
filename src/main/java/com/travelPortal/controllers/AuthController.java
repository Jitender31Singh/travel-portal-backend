package com.travelPortal.controllers;

import com.travelPortal.dtos.LoginRequest;
import com.travelPortal.dtos.RefreshTokenRequest;
import java.util.UUID;
import java.time.LocalDateTime;
import com.travelPortal.entities.Admin;
import com.travelPortal.exceptions.BadRequestException;
import com.travelPortal.exceptions.ResourceNotFoundException;
import com.travelPortal.repos.AdminRepo;
import com.travelPortal.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AdminRepo repository;

    private final PasswordEncoder encoder;

    private final JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<?> login(

            @RequestBody
            LoginRequest request){

        Admin admin =

                repository

                        .findByEmail(
                                request.getEmail()
                        )

                        .orElseThrow(

                                () -> new ResourceNotFoundException(
                                        "Admin not found"
                                )
                        );

        if(!encoder.matches(

                request.getPassword(),

                admin.getPassword()

        )){

            throw new BadRequestException(

                    "Invalid credentials"
            );
        }

        String token =

                jwtUtil.generateToken(

                        admin.getEmail()
                );

        String refreshToken = UUID.randomUUID().toString();
        admin.setRefreshToken(refreshToken);
        admin.setRefreshTokenExpiry(LocalDateTime.now().plusDays(7));
        repository.save(admin);

        return ResponseEntity.ok(

                Map.of(

                        "token", token,
                        "refreshToken", refreshToken
                )
        );
    }

    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(@RequestBody RefreshTokenRequest request) {
        String requestRefreshToken = request.getRefreshToken();
        
        Admin admin = repository.findByRefreshToken(requestRefreshToken)
                .orElseThrow(() -> new BadRequestException("Invalid refresh token"));
                
        if (admin.getRefreshTokenExpiry().isBefore(LocalDateTime.now())) {
            throw new BadRequestException("Refresh token was expired. Please make a new signin request");
        }
        
        if (!Boolean.TRUE.equals(admin.getEnabled())) {
            throw new BadRequestException("Admin account is disabled");
        }
        
        String token = jwtUtil.generateToken(admin.getEmail());
        String newRefreshToken = UUID.randomUUID().toString();
        
        admin.setRefreshToken(newRefreshToken);
        admin.setRefreshTokenExpiry(LocalDateTime.now().plusDays(7));
        repository.save(admin);
        
        return ResponseEntity.ok(
                Map.of(
                        "token", token,
                        "refreshToken", newRefreshToken
                )
        );
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestHeader("Authorization") String token) {
        String email = jwtUtil.extractEmail(token.replace("Bearer ", ""));
        repository.findByEmail(email).ifPresent(admin -> {
            admin.setRefreshToken(null);
            admin.setRefreshTokenExpiry(null);
            repository.save(admin);
        });
        return ResponseEntity.ok(Map.of("message", "Logged out successfully"));
    }

    @GetMapping("/token")
    public String test(

            @RequestHeader(
                    "Authorization"
            )
            String token){

        return jwtUtil.extractEmail(

                token.replace(
                        "Bearer ",
                        ""
                )
        );
    }


}