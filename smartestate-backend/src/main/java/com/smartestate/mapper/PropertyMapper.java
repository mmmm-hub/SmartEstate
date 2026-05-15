package com.smartestate.mapper;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

import org.springframework.stereotype.Component;

import com.smartestate.dto.property.PropertyRequest;
import com.smartestate.dto.property.PropertyResponse;
import com.smartestate.model.Property;

@Component
public class PropertyMapper {

    private static final Pattern NON_SLUG = Pattern.compile("[^a-z0-9]+");

    public PropertyResponse toResponse(Property property) {
        if (property == null) {
            return null;
        }
        return PropertyResponse.builder()
                .id(property.getId())
                .title(property.getTitle())
                .slug(property.getSlug())
                .price(property.getPrice())
                .currency(property.getCurrency())
                .bedrooms(property.getBedrooms())
                .bathrooms(property.getBathrooms())
                .areaSqm(property.getAreaSqm())
                .address(property.getAddress())
                .district(property.getDistrict())
                .city(property.getCity())
                .country(property.getCountry())
                .lat(property.getLat())
                .lng(property.getLng())
                .images(property.getImages() != null ? property.getImages() : List.of())
                .listingType(property.getListingType())
                .propertyType(property.getPropertyType())
                .features(property.getFeatures() != null ? property.getFeatures() : List.of())
                .description(property.getDescription())
                .yearBuilt(property.getYearBuilt())
                .energyRating(property.getEnergyRating())
                .ownerId(property.getOwnerId())
                .build();
    }

    public Property toEntity(PropertyRequest request, String ownerId) {
        String slug = request.getSlug();
        if (slug == null || slug.isBlank()) {
            slug = slugify(request.getTitle());
        }
        return Property.builder()
                .title(request.getTitle())
                .slug(slug)
                .price(request.getPrice())
                .currency(defaultIfBlank(request.getCurrency(), "EUR"))
                .bedrooms(defaultInt(request.getBedrooms(), 1))
                .bathrooms(defaultInt(request.getBathrooms(), 1))
                .areaSqm(request.getAreaSqm())
                .address(request.getAddress())
                .district(request.getDistrict())
                .city(request.getCity())
                .country(defaultIfBlank(request.getCountry(), "France"))
                .lat(request.getLat())
                .lng(request.getLng())
                .images(request.getImages() != null ? new ArrayList<>(request.getImages()) : new ArrayList<>())
                .listingType(request.getListingType())
                .propertyType(request.getPropertyType())
                .features(request.getFeatures() != null ? new ArrayList<>(request.getFeatures()) : new ArrayList<>())
                .description(request.getDescription())
                .yearBuilt(request.getYearBuilt())
                .energyRating(request.getEnergyRating())
                .ownerId(ownerId)
                .build();
    }

    public void updateEntity(Property property, PropertyRequest request) {
        if (request.getTitle() != null) {
            property.setTitle(request.getTitle());
        }
        if (request.getSlug() != null && !request.getSlug().isBlank()) {
            property.setSlug(request.getSlug());
        }
        if (request.getPrice() != null) {
            property.setPrice(request.getPrice());
        }
        if (request.getCurrency() != null) {
            property.setCurrency(request.getCurrency());
        }
        if (request.getBedrooms() != null) {
            property.setBedrooms(request.getBedrooms());
        }
        if (request.getBathrooms() != null) {
            property.setBathrooms(request.getBathrooms());
        }
        if (request.getAreaSqm() != null) {
            property.setAreaSqm(request.getAreaSqm());
        }
        if (request.getAddress() != null) {
            property.setAddress(request.getAddress());
        }
        if (request.getDistrict() != null) {
            property.setDistrict(request.getDistrict());
        }
        if (request.getCity() != null) {
            property.setCity(request.getCity());
        }
        if (request.getCountry() != null) {
            property.setCountry(request.getCountry());
        }
        if (request.getLat() != null) {
            property.setLat(request.getLat());
        }
        if (request.getLng() != null) {
            property.setLng(request.getLng());
        }
        if (request.getImages() != null) {
            property.setImages(new ArrayList<>(request.getImages()));
        }
        if (request.getListingType() != null) {
            property.setListingType(request.getListingType());
        }
        if (request.getPropertyType() != null) {
            property.setPropertyType(request.getPropertyType());
        }
        if (request.getFeatures() != null) {
            property.setFeatures(new ArrayList<>(request.getFeatures()));
        }
        if (request.getDescription() != null) {
            property.setDescription(request.getDescription());
        }
        if (request.getYearBuilt() != null) {
            property.setYearBuilt(request.getYearBuilt());
        }
        if (request.getEnergyRating() != null) {
            property.setEnergyRating(request.getEnergyRating());
        }
    }

    public String slugify(String input) {
        String normalized = Normalizer.normalize(input, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase(Locale.ROOT)
                .trim();
        String slug = NON_SLUG.matcher(normalized).replaceAll("-");
        return slug.replaceAll("^-|-$", "");
    }

    private String defaultIfBlank(String value, String fallback) {
        return value == null || value.isBlank() ? fallback : value;
    }

    private int defaultInt(Integer value, int fallback) {
        return value == null ? fallback : value;
    }
}
