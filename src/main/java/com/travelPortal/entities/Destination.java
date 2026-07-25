package com.travelPortal.entities;

import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document("destinations")
@Data
@Builder
public class Destination {

    @Id
    private String id;

    private String name;

    private String slug;

    private String shortDescription;

    private String description;

    private String heroImage;

    private Boolean active;

    private LocalDateTime createdAt;
}