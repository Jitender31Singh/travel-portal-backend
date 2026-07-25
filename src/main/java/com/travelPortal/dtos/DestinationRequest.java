package com.travelPortal.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DestinationRequest {

    @NotBlank
    private String name;

    @NotBlank
    private String slug;

    private String shortDescription;

    private String description;

    private String heroImage;
}