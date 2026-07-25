package com.travelPortal.repos;

import com.travelPortal.entities.Trek;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface TrekRepo extends MongoRepository<Trek,String> {

    Optional<Trek> findBySlug(String slug);

    List<Trek> findByDestinationId(String destinationId);

    List<Trek> findByActiveTrue();
    
    List<Trek> findByRegion(String region);
    
    List<Trek> findByDifficulty(String difficulty);
}