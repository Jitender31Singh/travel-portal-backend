package com.travelPortal.controllers.adminController;

import com.travelPortal.entities.Review;
import com.travelPortal.services.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/reviews")
@RequiredArgsConstructor
public class AdminReviewController {

    private final ReviewService service;

    @GetMapping("/pending")
    public List<Review> pending(){

        return service.pending();
    }

    @PutMapping("/{id}/approve")
    public Review approve(

            @PathVariable
            String id){

        return service.approve(
                id
        );
    }
}