package com.travelPortal.services.service;

import com.travelPortal.entities.TourPackage;
import java.util.List;

public interface TourPackageService {

    TourPackage save(
            TourPackage tourPackage
    );

    TourPackage update(
            String id,
            TourPackage tourPackage
    );

    List<TourPackage> getAll();

    List<TourPackage> getByDestination(
            String destinationId
    );

    TourPackage getBySlug(
            String slug
    );

    void delete(
            String id
    );
}