package com.travelPortal.entities;

import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Document("treks")
@Data
@Builder
public class Trek {

    @Id
    private String id;

    private String destinationId;

    private String slug;

    private String overview;

    private String title;

    private String region;

    private String difficulty;

    private Integer durationDays;

    private Integer durationNights;

    private Boolean customizable;

    private String pickupPoint;

    private String dropPoint;

    private Double distanceKm;

    private String accommodationType;

    private Integer maxGroupSize;

    private Integer minAge;

    private Integer maxAltitude;

    private List<String> bestMonths;

    private String transportIncluded;

    private String cancellationPolicy;

    private List<String> inclusions;

    private List<String> exclusions;

    private List<String> thingsToCarry;

    private Double price;

    private String coverImage;

    private Boolean active;

    private String startLocation;

    private String endLocation;

    private Integer altitudeGain;     // total climb

    private Integer baseAltitude;   // starting altitude

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private Double latitude;

    private Double longitude;

    private List<String> highlights;

}