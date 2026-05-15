package com.smartestate.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.smartestate.model.Property;

public interface PropertyRepository extends MongoRepository<Property, String> {
    Optional<Property> findBySlug(String slug);

    List<Property> findByCityContainingIgnoreCase(String city);

    List<Property> findByOwnerId(String ownerId);
}
