package com.travelPortal.controllers.publicController;

import com.travelPortal.entities.TourPackage;
import com.travelPortal.services.service.TourPackageService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/public/packages")
@RequiredArgsConstructor
public class PublicTourPackageController {

    private final TourPackageService service;

    @GetMapping
    public List<TourPackage> getAll(){

        return service.getAll();
    }

    @GetMapping("/{slug}")
    public TourPackage getPackage(

            @PathVariable
            String slug){

        return service.getBySlug(
                slug
        );
    }

    @GetMapping(
            "/destination/{destinationId}"
    )
    public List<TourPackage>
    byDestination(

            @PathVariable
            String destinationId){

        return service
                .getByDestination(
                        destinationId
                );
    }
}