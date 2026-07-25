package com.travelPortal.dtos;


import lombok.Data;

@Data
public class FAQRequest {

    private String referenceId;

    private Integer referenceType;

    private String question;

    private String answer;

    private Integer displayOrder;

    private Boolean active;
}