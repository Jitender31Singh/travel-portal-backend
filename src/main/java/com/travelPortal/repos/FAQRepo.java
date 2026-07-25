package com.travelPortal.repos;

import com.travelPortal.entities.FAQ;
import com.travelPortal.enums.ReferenceType;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface FAQRepo
        extends MongoRepository<
                FAQ,
                String> {

    List<FAQ>

    findByReferenceIdAndReferenceTypeAndActiveTrueOrderByDisplayOrderAsc(

            String referenceId,

            ReferenceType type
    );
}
