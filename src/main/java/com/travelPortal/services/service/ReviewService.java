package com.travelPortal.services.service;

import com.travelPortal.entities.Review;

import java.util.List;

public interface ReviewService {

    Review save(
            Review review
    );

    List<Review> getReviews(

            String referenceId,

            Integer type
    );

    List<Review> getAllReviews();

    List<Review> pending();

    Review approve(
            String id
    );
}