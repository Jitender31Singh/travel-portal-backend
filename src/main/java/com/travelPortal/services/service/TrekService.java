package com.travelPortal.services.service;

import com.travelPortal.entities.Trek;
import java.util.List;

public interface TrekService {

    Trek save(Trek trek);

    List<Trek> getAll();

    Trek getBySlug(String slug);

    List<Trek> getByDestination(String destinationId);
    
    List<Trek> getByRegion(String region);
    
    List<Trek> getByDifficulty(String difficulty);
}