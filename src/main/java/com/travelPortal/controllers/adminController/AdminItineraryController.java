package com.travelPortal.controllers.adminController;

import com.travelPortal.dtos.ItineraryRequest;
import com.travelPortal.entities.Itinerary;
import com.travelPortal.enums.ReferenceType;
import com.travelPortal.services.service.ItineraryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/itinerary")
@RequiredArgsConstructor
public class AdminItineraryController {

    private final ItineraryService service;

    @PostMapping
    public ResponseEntity<?> add(

            @RequestBody
            ItineraryRequest request){

        Itinerary itinerary =

                Itinerary.builder()

                        .referenceId(
                                request.getReferenceId())
                        .referenceType(
                                request.getReferenceType() != null ? ReferenceType.fromValue(request.getReferenceType()) : null)
                        .dayNumber(
                                request.getDayNumber())

                        .title(
                                request.getTitle())

                        .description(
                                request.getDescription())

                        .activities(
                                request.getActivities())

                        .stay(
                                request.getStay())

                        .meals(
                                request.getMeals())
                        .travelMode(
                                request.getTravelMode())
                        .distanceCovered(
                                request.getDistanceCovered())
                        .altitude(
                                request.getAltitude())
                        .active(
                                request.getActive())
                        .build();

        return ResponseEntity.ok(
                service.save(
                        itinerary
                )
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable String id,
            @RequestBody ItineraryRequest request){

        Itinerary itinerary =
                Itinerary.builder()
                        .referenceId(request.getReferenceId())
                        .referenceType(request.getReferenceType() != null ? ReferenceType.fromValue(request.getReferenceType()) : null)
                        .dayNumber(request.getDayNumber())
                        .title(request.getTitle())
                        .description(request.getDescription())
                        .activities(request.getActivities())
                        .stay(request.getStay())
                        .meals(request.getMeals())
                        .travelMode(request.getTravelMode())
                        .distanceCovered(request.getDistanceCovered())
                        .altitude(request.getAltitude())
                        .active(request.getActive())
                        .build();

        return ResponseEntity.ok(
                service.update(
                        id,
                        itinerary
                )
        );
    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable String id){

        service.delete(id);
    }
}