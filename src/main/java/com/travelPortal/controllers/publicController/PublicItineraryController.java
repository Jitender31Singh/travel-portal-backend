package com.travelPortal.controllers.publicController;

import com.travelPortal.entities.Itinerary;
import com.travelPortal.services.service.ItineraryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/public/itinerary")
@RequiredArgsConstructor
public class PublicItineraryController {

    private final ItineraryService service;

    @GetMapping("/{id}")
    public List<Itinerary> get(
            @PathVariable String id){

        return service.getByReference(id);
    }

    @GetMapping
    public List<Itinerary> getByParams(
            @org.springframework.web.bind.annotation.RequestParam(required = false) String referenceId,
            @org.springframework.web.bind.annotation.RequestParam(required = false) Integer type){

        if (referenceId != null && type != null) {
            return service.getByReference(referenceId, type);
        }
        if (referenceId != null) {
            return service.getByReference(referenceId);
        }
        return List.of();
    }
}
