package com.smartestate.service.impl;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;

import org.springframework.stereotype.Service;

import com.smartestate.dto.property.PropertyRequest;
import com.smartestate.dto.property.PropertyResponse;
import com.smartestate.dto.property.PropertySearchRequest;
import com.smartestate.exception.BadRequestException;
import com.smartestate.exception.ResourceNotFoundException;
import com.smartestate.mapper.PropertyMapper;
import com.smartestate.model.Property;
import com.smartestate.repository.PropertyRepository;
import com.smartestate.service.PropertyService;

@Service
public class PropertyServiceImpl implements PropertyService {

    private final PropertyRepository propertyRepository;
    private final PropertyMapper propertyMapper;

    public PropertyServiceImpl(PropertyRepository propertyRepository, PropertyMapper propertyMapper) {
        this.propertyRepository = propertyRepository;
        this.propertyMapper = propertyMapper;
    }

    @Override
    public List<PropertyResponse> findAll() {
        return propertyRepository.findAll().stream()
                .sorted(Comparator.comparing(Property::getTitle, String.CASE_INSENSITIVE_ORDER))
                .map(propertyMapper::toResponse)
                .toList();
    }

    @Override
    public PropertyResponse findById(String id) {
        return propertyMapper.toResponse(getPropertyOrThrow(id));
    }

    @Override
    public PropertyResponse findBySlug(String slug) {
        Property property = propertyRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found: " + slug));
        return propertyMapper.toResponse(property);
    }

    @Override
    public List<PropertyResponse> search(PropertySearchRequest request) {
        String query = request.getQuery() != null ? request.getQuery().trim().toLowerCase(Locale.ROOT) : "";
        return propertyRepository.findAll().stream()
                .filter(property -> matchesQuery(property, query))
                .filter(property -> matchesPrice(property, request.getMinPrice(), request.getMaxPrice()))
                .filter(property -> matchesBedrooms(property, request.getBedrooms()))
                .filter(property -> matchesEquals(property.getListingType(), request.getListingType()))
                .filter(property -> matchesEquals(property.getPropertyType(), request.getPropertyType()))
                .filter(property -> matchesDistrict(property, request.getDistrict()))
                .sorted(Comparator.comparing(Property::getPrice, Comparator.nullsLast(Double::compareTo)))
                .map(propertyMapper::toResponse)
                .toList();
    }

    @Override
    public PropertyResponse create(PropertyRequest request, String ownerId) {
        Property property = propertyMapper.toEntity(request, ownerId);
        ensureUniqueSlug(property.getSlug(), null);
        return propertyMapper.toResponse(propertyRepository.save(property));
    }

    @Override
    public PropertyResponse update(String id, PropertyRequest request) {
        Property property = getPropertyOrThrow(id);
        propertyMapper.updateEntity(property, request);
        if (request.getSlug() != null && !request.getSlug().isBlank()) {
            ensureUniqueSlug(request.getSlug(), id);
        }
        return propertyMapper.toResponse(propertyRepository.save(property));
    }

    @Override
    public void delete(String id) {
        if (!propertyRepository.existsById(id)) {
            throw new ResourceNotFoundException("Property not found: " + id);
        }
        propertyRepository.deleteById(id);
    }

    private Property getPropertyOrThrow(String id) {
        return propertyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found: " + id));
    }

    private void ensureUniqueSlug(String slug, String currentId) {
        propertyRepository.findBySlug(slug).ifPresent(existing -> {
            if (currentId == null || !existing.getId().equals(currentId)) {
                throw new BadRequestException("Slug already in use: " + slug);
            }
        });
    }

    private boolean matchesQuery(Property property, String query) {
        if (query.isEmpty()) {
            return true;
        }
        return contains(property.getTitle(), query)
                || contains(property.getCity(), query)
                || contains(property.getDistrict(), query)
                || contains(property.getAddress(), query);
    }

    private boolean matchesPrice(Property property, Double minPrice, Double maxPrice) {
        if (property.getPrice() == null) {
            return true;
        }
        if (minPrice != null && property.getPrice() < minPrice) {
            return false;
        }
        if (maxPrice != null && property.getPrice() > maxPrice) {
            return false;
        }
        return true;
    }

    private boolean matchesBedrooms(Property property, Integer bedrooms) {
        if (bedrooms == null) {
            return true;
        }
        return property.getBedrooms() != null && property.getBedrooms() >= bedrooms;
    }

    private boolean matchesDistrict(Property property, String district) {
        if (district == null || district.isBlank()) {
            return true;
        }
        return property.getDistrict() != null
                && property.getDistrict().equalsIgnoreCase(district.trim());
    }

    private boolean matchesEquals(String value, String expected) {
        if (expected == null || expected.isBlank()) {
            return true;
        }
        return value != null && value.equalsIgnoreCase(expected.trim());
    }

    private boolean contains(String value, String query) {
        return value != null && value.toLowerCase(Locale.ROOT).contains(query);
    }
}
