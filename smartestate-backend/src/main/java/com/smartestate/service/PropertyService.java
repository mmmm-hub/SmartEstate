package com.smartestate.service;

import java.util.List;

import com.smartestate.dto.property.PropertyRequest;
import com.smartestate.dto.property.PropertyResponse;
import com.smartestate.dto.property.PropertySearchRequest;

public interface PropertyService {
    List<PropertyResponse> findAll();

    PropertyResponse findById(String id);

    PropertyResponse findBySlug(String slug);

    List<PropertyResponse> search(PropertySearchRequest request);

    PropertyResponse create(PropertyRequest request, String ownerId);

    PropertyResponse update(String id, PropertyRequest request);

    void delete(String id);
}
