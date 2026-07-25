package com.travelPortal.repos;

import com.travelPortal.entities.Itinerary;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ItineraryRepo
        extends MongoRepository<Itinerary,String> {

    List<Itinerary> findByReferenceIdOrderByDayNumberAsc(
            String referenceId
    );

    List<Itinerary> findByReferenceIdAndReferenceTypeOrderByDayNumberAsc(
            String referenceId,
            com.travelPortal.enums.ReferenceType referenceType
    );
}