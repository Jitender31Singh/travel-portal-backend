package com.travelPortal.repos;

import com.travelPortal.entities.Admin;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface AdminRepo
        extends MongoRepository<Admin,String> {

    Optional<Admin> findByEmail(String email);

    Optional<Admin> findByRefreshToken(String refreshToken);

    boolean existsByEmail(String email);
}
