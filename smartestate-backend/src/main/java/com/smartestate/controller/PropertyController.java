package com.smartestate.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.smartestate.dto.property.PropertyRequest;
import com.smartestate.dto.property.PropertyResponse;
import com.smartestate.dto.property.PropertySearchRequest;
import com.smartestate.service.PropertyService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/properties")
@CrossOrigin(origins = "http://localhost:4200")
public class PropertyController {

    private final PropertyService propertyService;

    public PropertyController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }

    @GetMapping
    public List<PropertyResponse> list(
            @RequestParam(required = false) String query,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) Integer bedrooms,
            @RequestParam(required = false) String listingType,
            @RequestParam(required = false) String propertyType,
            @RequestParam(required = false) String district) {
        boolean hasFilters = query != null || minPrice != null || maxPrice != null || bedrooms != null
                || listingType != null || propertyType != null || district != null;
        if (!hasFilters) {
            return propertyService.findAll();
        }
        PropertySearchRequest search = new PropertySearchRequest();
        search.setQuery(query);
        search.setMinPrice(minPrice);
        search.setMaxPrice(maxPrice);
        search.setBedrooms(bedrooms);
        search.setListingType(listingType);
        search.setPropertyType(propertyType);
        search.setDistrict(district);
        return propertyService.search(search);
    }

    @GetMapping("/{id}")
    public PropertyResponse getById(@PathVariable String id) {
        return propertyService.findById(id);
    }

    @GetMapping("/slug/{slug}")
    public PropertyResponse getBySlug(@PathVariable String slug) {
        return propertyService.findBySlug(slug);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PropertyResponse create(@Valid @RequestBody PropertyRequest request) {
        return propertyService.create(request, null);
    }

    @PutMapping("/{id}")
    public PropertyResponse update(@PathVariable String id, @Valid @RequestBody PropertyRequest request) {
        return propertyService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        propertyService.delete(id);
    }
}
