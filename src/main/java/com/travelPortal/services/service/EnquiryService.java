package com.travelPortal.services.service;


import com.travelPortal.dtos.EnquiryRequest;

public interface EnquiryService {

    void sendMail(
            EnquiryRequest request
    );

    String getWhatsappUrl(
            EnquiryRequest request
    );
}