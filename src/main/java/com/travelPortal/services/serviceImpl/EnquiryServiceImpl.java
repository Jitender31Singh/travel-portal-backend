package com.travelPortal.services.serviceImpl;



import com.travelPortal.dtos.EnquiryRequest;
import com.travelPortal.services.service.EnquiryService;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Service
@RequiredArgsConstructor
public class EnquiryServiceImpl
        implements EnquiryService {

    private final JavaMailSender sender;

    @Value("${tour.enquiry.receiver-email}")
    private String receiverEmail;

    @Value("${tour.enquiry.whatsapp-number}")
    private String whatsappNumber;

    @Override
    public void sendMail(
            EnquiryRequest request) {

        SimpleMailMessage mail =
                new SimpleMailMessage();

        mail.setTo(receiverEmail);

        mail.setSubject(
                "New Travel Enquiry"
        );

        mail.setText(

                "Subject : "
                        + request.getSubject()

                        + "\nName : "

                        + request.getName()

                        + "\nEmail : "

                        + request.getEmail()

                        + "\nPhone : "

                        + request.getPhone()

                        + "\nTravel Date : "

                        + request.getTravelDate()

                        + "\nTravellers : "

                        + request.getTravelers()

                        + "\nMessage : "

                        + request.getMessage()
        );

        sender.send(mail);
    }

    @Override
    public String getWhatsappUrl(
            EnquiryRequest request) {

        String message =

                "New Enquiry%0A"

                        + "Name: "

                        + request.getName()

                        + "%0A"

                        + "Phone: "

                        + request.getPhone()

                        + "%0A"

                        + "Subject: "

                        + request.getSubject();

        return

                "https://wa.me/"
                        + whatsappNumber

                        + "?text="

                        + URLEncoder.encode(
                        message,
                        StandardCharsets.UTF_8
                );
    }
}