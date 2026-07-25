package com.travelPortal.controllers.publicController;


import com.travelPortal.services.service.DestinationService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/public/destinations")
@RequiredArgsConstructor
public class PublicDestinationController {

    private final DestinationService service;

    @GetMapping
    public Object getDestinations() {

        return service.getAll();
    }

    @GetMapping("/{slug}")
    public Object getDestination(
            @PathVariable String slug) {

        return service.getBySlug(slug);
    }
}
