package com.travelPortal.repos;

import com.travelPortal.entities.TourPackage;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;


public interface TourPackageRepo
        extends MongoRepository<TourPackage,String> {

    Optional<TourPackage> findBySlug(
            String slug
    );

    List<TourPackage> findByDestinationId(
            String destinationId
    );

    List<TourPackage> findByActiveTrue();

    Boolean existsBySlug(
            String slug
    );
}