package com.travelPortal.services.serviceImpl;

import com.travelPortal.entities.PackageImage;
import com.travelPortal.enums.ReferenceType;
import com.travelPortal.exceptions.BadRequestException;
import com.travelPortal.exceptions.ResourceNotFoundException;
import com.travelPortal.repos.PackageImageRepo;
import com.travelPortal.services.service.PackageImageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PackageImageServiceImpl
        implements PackageImageService {

    private final PackageImageRepo repository;

    private static final int LIMIT = 15;

    @Override
    public PackageImage save(
            PackageImage image) {

        long count =

                repository
                        .countByParentIdAndReferenceType(

                                image.getParentId(),

                                image.getReferenceType()
                        );

        if(count >= LIMIT){

            throw new BadRequestException(
                    "Maximum image limit reached"
            );
        }

        image.setCreatedAt(
                LocalDateTime.now()
        );

        return repository.save(
                image
        );
    }

    @Override
    public List<PackageImage>
    getImages(

            String parentId,

            Integer type){

        return repository

                .findByParentIdAndReferenceTypeOrderByDisplayOrderAsc(

                        parentId,

                        ReferenceType.fromValue(
                                type
                        )
                );
    }

    @Override
    public void delete(String id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Image not found");
        }
        repository.deleteById(id);
    }
}
