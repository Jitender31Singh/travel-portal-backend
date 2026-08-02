package com.travelPortal.security;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;
import java.util.List;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    @Value("${frontend.url}")
    private String frontendUrl;

    @Bean
    SecurityFilterChain filter(

            HttpSecurity http)

            throws Exception {

        http

                .csrf(
                        csrf -> csrf.disable()
                )
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))

                .authorizeHttpRequests(

                        auth -> auth

                                .requestMatchers(

                                        "/",
                                        "/error",
                                        "/favicon.ico",
                                        "/api/health",
                                        "/test",

                                        "/api/public/**",

                                        "/api/auth/**",
                                        "/uploads/**",
                                        "/v3/api-docs/**",
                                        "/swagger-ui/**",
                                        "/swagger-ui.html"

                                )

                                .permitAll()

                                .requestMatchers(

                                        "/api/admin/**"

                                )

                                .authenticated()

                                .anyRequest()

                                .authenticated()
                )

                .addFilterBefore(

                        jwtFilter,

                        UsernamePasswordAuthenticationFilter.class
                )

                .formLogin(
                        form -> form.disable()
                )

                .httpBasic(
                        basic -> basic.disable()
                );

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOriginPatterns(Arrays.asList(
                "http://localhost:3000",
                frontendUrl != null ? frontendUrl : "*",
                "https://*.vercel.app",
                "https://*.onrender.com",
                "https://*.netlify.app",
                "https://travel-portal-frontend.vercel.app",
                "https://goonnextrip.com",
                "https://www.goonnextrip.com"
        ));
        config.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH", "HEAD"));
        config.setAllowedHeaders(Arrays.asList("*"));
        config.setAllowCredentials(true);
        config.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }
}