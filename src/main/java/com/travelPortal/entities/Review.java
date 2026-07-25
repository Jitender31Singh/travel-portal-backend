package com.travelPortal.entities;

import com.travelPortal.enums.ReferenceType;

import lombok.*;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document("reviews")
public class Review {

    @Id
    private String id;

    private String referenceId;

    private ReferenceType referenceType;

    private String userName;

    private String email;

    private Integer rating;

    private String comment;

    private Boolean approved;

    private Boolean active;

    private LocalDateTime createdAt;
}