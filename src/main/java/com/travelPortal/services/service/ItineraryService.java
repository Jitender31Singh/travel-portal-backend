package com.travelPortal.services.service;


import com.travelPortal.entities.Itinerary;

import java.util.List;

public interface ItineraryService {

    Itinerary save(
            Itinerary itinerary
    );

    Itinerary update(
            String id,
            Itinerary itinerary
    );

    List<Itinerary> getByReference(
            String referenceId
    );

    List<Itinerary> getByReference(
            String referenceId,
            Integer referenceType
    );

    void delete(
            String id
    );
}