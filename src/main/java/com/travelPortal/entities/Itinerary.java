package com.travelPortal.entities;

import com.travelPortal.enums.ReferenceType;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document("itineraries")
public class Itinerary {

    @Id
    private String id;

    private String referenceId;

    private ReferenceType referenceType;

    private Integer dayNumber;

    private String title;

    private String description;

    private List<String> activities;

    private String stay;

    private String meals;

    private String travelMode;

    private String distanceCovered;

    private String altitude;

    private Boolean active;

    private LocalDateTime createdAt;
}