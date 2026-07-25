package com.travelPortal.services.serviceImpl;

import com.travelPortal.entities.Itinerary;
import com.travelPortal.enums.ReferenceType;
import com.travelPortal.exceptions.ResourceNotFoundException;
import com.travelPortal.repos.ItineraryRepo;
import com.travelPortal.services.service.ItineraryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ItineraryServiceImpl
        implements ItineraryService {

    private final ItineraryRepo repository;

    @Override
    public Itinerary save(
            Itinerary itinerary) {

        itinerary.setCreatedAt(
                LocalDateTime.now()
        );

        itinerary.setActive(true);

        return repository.save(
                itinerary
        );
    }

    @Override
    public Itinerary update(
            String id,
            Itinerary itinerary) {

        Itinerary old = repository
                .findById(id)
                .orElseThrow(
                        () -> new ResourceNotFoundException(
                                "Itinerary not found"
                        )
                );

        old.setReferenceId(itinerary.getReferenceId());
        old.setReferenceType(itinerary.getReferenceType());
        old.setDayNumber(itinerary.getDayNumber());
        old.setTitle(itinerary.getTitle());
        old.setDescription(itinerary.getDescription());
        old.setActivities(itinerary.getActivities());
        old.setStay(itinerary.getStay());
        old.setMeals(itinerary.getMeals());
        old.setTravelMode(itinerary.getTravelMode());
        old.setDistanceCovered(itinerary.getDistanceCovered());
        old.setAltitude(itinerary.getAltitude());
        if (itinerary.getActive() != null) {
            old.setActive(itinerary.getActive());
        }

        return repository.save(old);
    }

    @Override
    public List<Itinerary> getByReference(
            String referenceId) {

        return repository
                .findByReferenceIdOrderByDayNumberAsc(
                        referenceId
                );
    }

    @Override
    public List<Itinerary> getByReference(
            String referenceId,
            Integer referenceType) {

        if (referenceType != null) {
            return repository
                    .findByReferenceIdAndReferenceTypeOrderByDayNumberAsc(
                            referenceId,
                            ReferenceType.fromValue(referenceType)
                    );
        }
        return getByReference(referenceId);
    }

    @Override
    public void delete(
            String id) {

        repository.deleteById(id);
    }
}
