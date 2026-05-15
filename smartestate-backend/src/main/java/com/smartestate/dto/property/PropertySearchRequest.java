package com.smartestate.dto.property;

import lombok.Data;

@Data
public class PropertySearchRequest {
    private String query;
    private Double minPrice;
    private Double maxPrice;
    private Integer bedrooms;
    private String listingType;
    private String propertyType;
    private String district;
}
