package com.travelPortal.controllers.adminController;

import com.travelPortal.dtos.DestinationRequest;
import com.travelPortal.entities.Destination;
import com.travelPortal.services.service.DestinationService;
import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/admin/destinations")
@RequiredArgsConstructor
public class AdminDestinationController {

    private final DestinationService service;

    @PostMapping
    public ResponseEntity<?> addDestination(
            @RequestBody
            DestinationRequest request) {
        return ResponseEntity.ok(
                service.save(request)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(

            @PathVariable String id,

            @RequestBody Destination destination) {

        return ResponseEntity.ok(

                service.update(
                        id,
                        destination
                )
        );
    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable String id) {

        service.delete(id);
    }
}