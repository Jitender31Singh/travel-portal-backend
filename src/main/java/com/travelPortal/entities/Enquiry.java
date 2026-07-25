package com.travelPortal.entities;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
@Document("enquiries")
@Data
public class Enquiry {

    @Id
    private String id;

    private String referenceId;

    private String type;

    private String fullName;

    private String email;

    private String mobile;

    private String travelDate;

    private Integer travellers;

    private String message;

    private String status;

    private LocalDateTime createdAt;
}