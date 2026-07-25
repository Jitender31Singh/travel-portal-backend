package com.travelPortal.entities;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "admins")
public class Admin {

    @Id
    private String id;

    private String username;

    private String email;

    private String password;

    private Boolean enabled;

    private String refreshToken;

    private LocalDateTime refreshTokenExpiry;

    private LocalDateTime createdAt;
}