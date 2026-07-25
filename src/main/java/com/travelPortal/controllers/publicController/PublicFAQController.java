package com.travelPortal.controllers.publicController;

import com.travelPortal.entities.FAQ;
import com.travelPortal.services.service.FAQService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/public/faqs")
@RequiredArgsConstructor
public class PublicFAQController {

    private final FAQService service;

    @GetMapping
    public List<FAQ> get(

            @RequestParam
            String referenceId,

            @RequestParam
            Integer type){

        return service.getFaqs(

                referenceId,

                type
        );
    }
}