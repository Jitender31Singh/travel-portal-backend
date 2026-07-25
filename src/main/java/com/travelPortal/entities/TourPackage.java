package com.travelPortal.entities;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document("tour_packages")
public class TourPackage {

    @Id
    private String id;

    private String destinationId;

    private String title;

    private String slug;

    private String overview;

    private Double price;

    private Integer durationDays;

    private Integer durationNights;

    private List<String> inclusions;

    private List<String> exclusions;


    private String pickupPoint;

    private String dropPoint;

    private String bestTimeToVisit;

    private String accommodationType;

    private String transportIncluded;

    private Integer maxGroupSize;

    private Integer minAge;

    private Boolean customizable;

    private String difficulty;

    private List<String> thingsToCarry;

    private String coverImage;

    private String cancellationPolicy;

    private String termsAndConditions;

    private Boolean active;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
    private Double rating;
    private Integer reviewCount;
}