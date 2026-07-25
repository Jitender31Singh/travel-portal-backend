package com.travelPortal.services.serviceImpl;

import com.travelPortal.entities.TourPackage;
import com.travelPortal.exceptions.BadRequestException;
import com.travelPortal.exceptions.ResourceNotFoundException;
import com.travelPortal.repos.TourPackageRepo;
import com.travelPortal.services.service.TourPackageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TourPackageServiceImpl
        implements TourPackageService {

    private final TourPackageRepo repository;

    @Override
    public TourPackage save(
            TourPackage pkg) {

        if(repository.existsBySlug(
                pkg.getSlug())) {

            throw new BadRequestException(
                    "Slug already exists"
            );
        }

        pkg.setCreatedAt(
                LocalDateTime.now()
        );

        pkg.setUpdatedAt(
                LocalDateTime.now()
        );

        if(pkg.getActive()==null){

            pkg.setActive(true);
        }

        return repository.save(pkg);
    }

    @Override
    public TourPackage update(
            String id,
            TourPackage pkg) {

        TourPackage old = repository
                .findById(id)
                .orElseThrow(
                        () -> new ResourceNotFoundException(
                                "Package not found"
                        )
                );

        if (pkg.getSlug() != null && !pkg.getSlug().equals(old.getSlug())) {
            if (repository.existsBySlug(pkg.getSlug())) {
                throw new BadRequestException(
                        "Slug already exists"
                );
            }
        }

        old.setDestinationId(pkg.getDestinationId());
        old.setTitle(pkg.getTitle());
        old.setSlug(pkg.getSlug());
        old.setOverview(pkg.getOverview());
        old.setPrice(pkg.getPrice());
        old.setDurationDays(pkg.getDurationDays());
        old.setDurationNights(pkg.getDurationNights());
        old.setInclusions(pkg.getInclusions());
        old.setExclusions(pkg.getExclusions());
        old.setCoverImage(pkg.getCoverImage());
        old.setCustomizable(pkg.getCustomizable());
        if (pkg.getActive() != null) {
            old.setActive(pkg.getActive());
        }
        old.setBestTimeToVisit(pkg.getBestTimeToVisit());
        old.setDropPoint(pkg.getDropPoint());
        old.setPickupPoint(pkg.getPickupPoint());
        old.setAccommodationType(pkg.getAccommodationType());
        old.setCancellationPolicy(pkg.getCancellationPolicy());
        old.setMaxGroupSize(pkg.getMaxGroupSize());
        old.setDifficulty(pkg.getDifficulty());
        old.setMinAge(pkg.getMinAge());
        old.setTermsAndConditions(pkg.getTermsAndConditions());
        old.setThingsToCarry(pkg.getThingsToCarry());
        old.setTransportIncluded(pkg.getTransportIncluded());
        old.setUpdatedAt(
                LocalDateTime.now()
        );

        return repository.save(old);
    }

    @Override
    public List<TourPackage> getAll() {

        return repository.findByActiveTrue();
    }

    @Override
    public List<TourPackage>
    getByDestination(
            String destinationId) {

        return repository
                .findByDestinationId(
                        destinationId
                );
    }

    @Override
    public TourPackage getBySlug(
            String slug) {

        return repository
                .findBySlug(slug)

                .orElseThrow(
                        () -> new ResourceNotFoundException(
                                "Package not found"
                        )
                );
    }

    @Override
    public void delete(
            String id) {

        repository.deleteById(id);
    }
}