package com.travelPortal.dtos;

import lombok.Data;

@Data
public class ReviewRequest {

    private String referenceId;

    private Integer referenceType;

    private String userName;

    private String email;

    private Integer rating;

    private String comment;
}