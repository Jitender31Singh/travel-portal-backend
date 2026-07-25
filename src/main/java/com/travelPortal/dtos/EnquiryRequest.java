package com.travelPortal.dtos;


import lombok.Data;

@Data
public class EnquiryRequest {

    private String name;

    private String phone;

    private String email;

    private String subject;

    private String travelDate;

    private Integer travelers;

    private String message;
}
