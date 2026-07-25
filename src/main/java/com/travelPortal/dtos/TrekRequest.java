package com.travelPortal.dtos;

import lombok.Data;
import java.util.List;

@Data
public class TrekRequest {

    private String destinationId;
    private String title;
    private String slug;
    private String overview;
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
    private Integer altitudeGain;
    private Integer baseAltitude;
    private Double latitude;
    private Double longitude;
    private List<String> highlights;
}
