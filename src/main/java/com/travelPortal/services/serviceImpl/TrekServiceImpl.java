package com.travelPortal.services.serviceImpl;

import com.travelPortal.entities.Trek;
import com.travelPortal.exceptions.ResourceNotFoundException;
import com.travelPortal.repos.TrekRepo;
import com.travelPortal.services.service.TrekService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrekServiceImpl implements TrekService {

    @Autowired
    private final TrekRepo trekRepo;

    public TrekServiceImpl(TrekRepo trekRepo) {
        this.trekRepo = trekRepo;
    }

    @Override
    public Trek save(Trek trek) {
        return trekRepo.save(trek);
    }

    @Override
    public List<Trek> getAll() {
        return trekRepo.findByActiveTrue();
    }

    @Override
    public Trek getBySlug(String slug) {
        return trekRepo.findBySlug(slug) .orElseThrow(
                () -> new ResourceNotFoundException(
                        "Trek not found"
                )
        );
    }

    @Override
    public List<Trek> getByDestination(String destinationId) {
        return trekRepo.findByDestinationId(destinationId);
    }

    @Override
    public List<Trek> getByRegion(String region) {
        return trekRepo.findByRegion(region);
    }

    @Override
    public List<Trek> getByDifficulty(String difficulty) {
        return trekRepo.findByDifficulty(difficulty);
    }
}

