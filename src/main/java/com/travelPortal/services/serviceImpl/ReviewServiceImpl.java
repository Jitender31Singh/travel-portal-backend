package com.travelPortal.services.serviceImpl;

import com.travelPortal.entities.Review;
import com.travelPortal.enums.ReferenceType;
import com.travelPortal.exceptions.BadRequestException;
import com.travelPortal.exceptions.ResourceNotFoundException;
import com.travelPortal.repos.ReviewRepo;
import com.travelPortal.services.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl
        implements ReviewService {

    private final ReviewRepo repository;

    @Override
    public Review save(
            Review review) {

        review.setApproved(
                false
        );

        review.setActive(
                true
        );

        review.setCreatedAt(
                LocalDateTime.now()
        );

        if(review.getRating() < 1
                || review.getRating() > 5){

            throw new BadRequestException(
                    "Rating must be 1-5"
            );
        }

        return repository.save(
                review
        );
    }

    @Override
    public List<Review> getReviews(

            String referenceId,

            Integer type){

        return repository

                .findByReferenceIdAndReferenceTypeAndApprovedTrueAndActiveTrue(

                        referenceId,

                        ReferenceType.fromValue(
                                type
                        )
                );
    }

    @Override
    public List<Review> getAllReviews() {
        return repository.findByActiveTrue();
    }

    @Override
    public List<Review> pending() {

        return repository
                .findByApprovedFalse();
    }

    @Override
    public Review approve(
            String id){

        Review review =

                repository.findById(id)

                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Review not found"
                                )
                        );

        review.setApproved(
                true
        );

        return repository.save(
                review
        );
    }
}