package com.travelPortal.controllers.adminController;

import com.travelPortal.dtos.TrekRequest;
import com.travelPortal.entities.Trek;
import com.travelPortal.services.service.TrekService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/treks")
@RequiredArgsConstructor
public class AdminTrekController {

    private final TrekService service;

    @PostMapping
    public ResponseEntity<?> save(
            @RequestBody TrekRequest request) {

        Trek trek = Trek.builder()
                .destinationId(request.getDestinationId())
                .title(request.getTitle())
                .slug(request.getSlug())
                .overview(request.getOverview())
                .region(request.getRegion())
                .difficulty(request.getDifficulty())
                .durationDays(request.getDurationDays())
                .durationNights(request.getDurationNights())
                .customizable(request.getCustomizable())
                .pickupPoint(request.getPickupPoint())
                .dropPoint(request.getDropPoint())
                .distanceKm(request.getDistanceKm())
                .accommodationType(request.getAccommodationType())
                .maxGroupSize(request.getMaxGroupSize())
                .minAge(request.getMinAge())
                .maxAltitude(request.getMaxAltitude())
                .bestMonths(request.getBestMonths())
                .transportIncluded(request.getTransportIncluded())
                .cancellationPolicy(request.getCancellationPolicy())
                .inclusions(request.getInclusions())
                .exclusions(request.getExclusions())
                .thingsToCarry(request.getThingsToCarry())
                .price(request.getPrice())
                .coverImage(request.getCoverImage())
                .active(request.getActive() != null ? request.getActive() : true)
                .startLocation(request.getStartLocation())
                .endLocation(request.getEndLocation())
                .altitudeGain(request.getAltitudeGain())
                .baseAltitude(request.getBaseAltitude())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .highlights(request.getHighlights())
                .build();

        return ResponseEntity.ok(service.save(trek));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable String id,
            @RequestBody TrekRequest request) {

        Trek trek = Trek.builder()
                .id(id)
                .destinationId(request.getDestinationId())
                .title(request.getTitle())
                .slug(request.getSlug())
                .overview(request.getOverview())
                .region(request.getRegion())
                .difficulty(request.getDifficulty())
                .durationDays(request.getDurationDays())
                .durationNights(request.getDurationNights())
                .customizable(request.getCustomizable())
                .pickupPoint(request.getPickupPoint())
                .dropPoint(request.getDropPoint())
                .distanceKm(request.getDistanceKm())
                .accommodationType(request.getAccommodationType())
                .maxGroupSize(request.getMaxGroupSize())
                .minAge(request.getMinAge())
                .maxAltitude(request.getMaxAltitude())
                .bestMonths(request.getBestMonths())
                .transportIncluded(request.getTransportIncluded())
                .cancellationPolicy(request.getCancellationPolicy())
                .inclusions(request.getInclusions())
                .exclusions(request.getExclusions())
                .thingsToCarry(request.getThingsToCarry())
                .price(request.getPrice())
                .coverImage(request.getCoverImage())
                .active(request.getActive() != null ? request.getActive() : true)
                .startLocation(request.getStartLocation())
                .endLocation(request.getEndLocation())
                .altitudeGain(request.getAltitudeGain())
                .baseAltitude(request.getBaseAltitude())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .highlights(request.getHighlights())
                .build();

        return ResponseEntity.ok(service.save(trek));
    }
}