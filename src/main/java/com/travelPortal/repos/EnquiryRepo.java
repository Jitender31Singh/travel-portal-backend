package com.travelPortal.repos;


import com.travelPortal.entities.Enquiry;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface EnquiryRepo
        extends MongoRepository<Enquiry,String> {

//    List<Enquiry> findByPackageId(String packageId);
}