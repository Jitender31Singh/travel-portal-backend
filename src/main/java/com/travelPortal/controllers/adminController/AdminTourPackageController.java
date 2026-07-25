package com.travelPortal.controllers.adminController;

import com.travelPortal.dtos.TourPackageRequest;
import com.travelPortal.entities.TourPackage;
import com.travelPortal.services.service.TourPackageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/packages")
@RequiredArgsConstructor
public class AdminTourPackageController {

    private final TourPackageService service;

    @PostMapping
    public ResponseEntity<?> add(

            @RequestBody
            TourPackageRequest request){

        TourPackage pkg = TourPackage.builder().destinationId(
                                request.getDestinationId())
                        .title(request.getTitle())
                        .slug(request.getSlug())
                        .overview(request.getOverview())
                        .price(request.getPrice())
                        .durationDays(request.getDurationDays())
                        .durationNights(request.getDurationNights())
                        .inclusions(request.getInclusions())
                        .exclusions(request.getExclusions())
                        .coverImage(request.getCoverImage())
                        .customizable(request.getCustomizable())
                        .active(request.getActive())
                        .bestTimeToVisit(request.getBestTimeToVisit())
                        .dropPoint(request.getDropPoint())
                        .pickupPoint(request.getPickupPoint())
                        .accommodationType(request.getAccommodationType())
                        .cancellationPolicy(request.getCancellationPolicy())
                        .maxGroupSize(request.getMaxGroupSize())
                        .difficulty(request.getDifficulty())
                        .minAge(request.getMinAge())
                        .termsAndConditions(request.getTermsAndConditions())
                        .thingsToCarry(request.getThingsToCarry())
                        .transportIncluded(request.getTransportIncluded())
                        .build();

        return ResponseEntity.ok(

                service.save(pkg)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable String id,
            @RequestBody TourPackageRequest request){

        TourPackage pkg = TourPackage.builder()
                        .id(id)
                        .destinationId(request.getDestinationId())
                        .title(request.getTitle())
                        .slug(request.getSlug())
                        .overview(request.getOverview())
                        .price(request.getPrice())
                        .durationDays(request.getDurationDays())
                        .durationNights(request.getDurationNights())
                        .inclusions(request.getInclusions())
                        .exclusions(request.getExclusions())
                        .coverImage(request.getCoverImage())
                        .customizable(request.getCustomizable())
                        .active(request.getActive())
                        .bestTimeToVisit(request.getBestTimeToVisit())
                        .dropPoint(request.getDropPoint())
                        .pickupPoint(request.getPickupPoint())
                        .accommodationType(request.getAccommodationType())
                        .cancellationPolicy(request.getCancellationPolicy())
                        .maxGroupSize(request.getMaxGroupSize())
                        .difficulty(request.getDifficulty())
                        .minAge(request.getMinAge())
                        .termsAndConditions(request.getTermsAndConditions())
                        .thingsToCarry(request.getThingsToCarry())
                        .transportIncluded(request.getTransportIncluded())
                        .build();

        return ResponseEntity.ok(
                service.update(id, pkg)
        );
    }
}