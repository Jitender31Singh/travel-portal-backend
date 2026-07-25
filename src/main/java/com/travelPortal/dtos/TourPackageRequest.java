package com.travelPortal.dtos;

import lombok.Data;

import java.util.List;

@Data
public class TourPackageRequest {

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

    private List<String> thingsToCarry;

    private String difficulty;

    private String cancellationPolicy;

    private String termsAndConditions;

    private String coverImage;

    private Boolean customizable;

    private Boolean active;

}