package com.travelPortal.controllers.publicController;



import com.travelPortal.dtos.EnquiryRequest;
import com.travelPortal.services.service.EnquiryService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/public/enquiry")
@RequiredArgsConstructor
public class EnquiryController {

    private final EnquiryService service;

    @PostMapping
    public ResponseEntity<?> submit(@RequestBody EnquiryRequest request){
        service.sendMail(request);
        return ResponseEntity.ok(Map.of("message", "Enquiry sent"));
    }
}