package com.travelPortal.controllers.publicController;

import com.travelPortal.dtos.ReviewRequest;
import com.travelPortal.entities.Review;
import com.travelPortal.enums.ReferenceType;
import com.travelPortal.services.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/public/reviews")
@RequiredArgsConstructor
public class PublicReviewController {

    private final ReviewService service;

    @PostMapping
    public ResponseEntity<?> save(

            @RequestBody
            ReviewRequest request){

        System.out.println(request.getReferenceType());
        System.out.println(ReferenceType.fromValue(request.getReferenceType()));

        Review review =

                Review.builder()

                        .referenceId(
                                request.getReferenceId())

                        .referenceType(

                                ReferenceType.fromValue(

                                        request.getReferenceType()
                                )
                        )

                        .userName(
                                request.getUserName())

                        .email(
                                request.getEmail())

                        .rating(
                                request.getRating())

                        .comment(
                                request.getComment())

                        .build();

        return ResponseEntity.ok(

                service.save(
                        review
                )
        );
    }

    @GetMapping("/all")
    public List<Review> getAll(){
        return service.getAllReviews();
    }


    @GetMapping
    public List<Review> get(

            @RequestParam
            String referenceId,

            @RequestParam
            Integer type){

        return service.getReviews(

                referenceId,

                type
        );
    }
}