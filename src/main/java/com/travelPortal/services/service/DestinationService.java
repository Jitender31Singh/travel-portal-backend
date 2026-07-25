package com.travelPortal.services.service;

import com.travelPortal.dtos.DestinationRequest;
import com.travelPortal.entities.Destination;

import java.util.List;

public interface DestinationService {
    Destination save(
            DestinationRequest destinationRequest
    );

    List<Destination> getAll();

    Destination getBySlug(
            String slug
    );

    Destination update(
            String id,
            Destination destination
    );

    void delete(
            String id
    );
}
