package com.travelPortal.services.serviceImpl;


import com.travelPortal.dtos.DestinationRequest;
import com.travelPortal.entities.Destination;
import com.travelPortal.exceptions.BadRequestException;
import com.travelPortal.exceptions.ResourceNotFoundException;
import com.travelPortal.repos.DestinationRepo;
import com.travelPortal.services.service.DestinationService;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DestinationServiceImpl
        implements DestinationService {

    private final DestinationRepo repository;

    @Override
    public Destination save(
            DestinationRequest destinationRequest) {
        Destination destination =
                Destination.builder()

                        .name(destinationRequest.getName())

                        .slug(destinationRequest.getSlug())

                        .description(
                                destinationRequest.getDescription())

                        .shortDescription(
                                destinationRequest.getShortDescription())

                        .heroImage(
                                destinationRequest.getHeroImage())

                        .build();


        if(repository.existsBySlug(
                destination.getSlug())) {

            throw new BadRequestException(
                    "Slug already exists"
            );
        }

        destination.setCreatedAt(
                LocalDateTime.now());

        destination.setActive(true);

        return repository.save(
                destination
        );
    }

    @Override
    public List<Destination> getAll() {

        return repository.findByActiveTrue();
    }

    @Override
    public Destination getBySlug(
            String slug) {

        return repository.findBySlug(slug)

                .orElseThrow(
                        () -> new ResourceNotFoundException(
                                "Destination not found"
                        )
                );
    }

    @Override
    public Destination update(
            String id,
            Destination req) {

        Destination old =
                repository.findById(id)

                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Destination not found"
                                )
                        );

        old.setName(req.getName());

        old.setSlug(req.getSlug());

        old.setDescription(
                req.getDescription());

        old.setShortDescription(
                req.getShortDescription());

        old.setHeroImage(
                req.getHeroImage());

        return repository.save(old);
    }

    @Override
    public void delete(
            String id) {

        repository.deleteById(id);
    }
}
