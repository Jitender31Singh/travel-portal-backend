package com.travelPortal.repos;

import com.travelPortal.entities.PackageImage;
import com.travelPortal.enums.ReferenceType;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface PackageImageRepo
        extends MongoRepository<
                PackageImage,
                String> {

    List<PackageImage>
    findByParentIdAndReferenceTypeOrderByDisplayOrderAsc(

            String parentId,

            ReferenceType referenceType
    );

    Optional<PackageImage>
    findByParentIdAndReferenceTypeAndCoverImageTrue(

            String parentId,

            ReferenceType type
    );

    long countByParentIdAndReferenceType(

            String parentId,

            ReferenceType referenceType
    );
}