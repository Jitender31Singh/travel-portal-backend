package com.travelPortal.repos;

import com.travelPortal.entities.Review;
import com.travelPortal.enums.ReferenceType;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ReviewRepo
        extends MongoRepository<
        Review,
        String> {

    List<Review>

    findByReferenceIdAndReferenceTypeAndApprovedTrueAndActiveTrue(

            String referenceId,

            ReferenceType type
    );

    List<Review>

    findByApprovedFalse();

    List<Review> findByActiveTrue();
}