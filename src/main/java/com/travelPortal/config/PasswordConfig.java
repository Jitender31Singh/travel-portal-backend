package com.travelPortal.config;

import org.springframework.context.annotation.*;

import org.springframework.security.crypto.bcrypt.*;

import org.springframework.security.crypto.password.*;

@Configuration
public class PasswordConfig {

    @Bean
    public PasswordEncoder encoder(){

        return new BCryptPasswordEncoder();
    }
}
