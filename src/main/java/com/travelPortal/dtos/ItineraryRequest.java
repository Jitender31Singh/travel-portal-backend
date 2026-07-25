package com.travelPortal.dtos;


import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class ItineraryRequest {

    private String referenceId;

    private Integer referenceType;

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