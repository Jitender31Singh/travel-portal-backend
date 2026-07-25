package com.travelPortal.repos;


import com.travelPortal.entities.Destination;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface DestinationRepo
        extends MongoRepository<Destination,String> {

    Optional<Destination> findBySlug(
            String slug
    );

    List<Destination> findByActiveTrue();

    Boolean existsBySlug(
            String slug
    );
}
