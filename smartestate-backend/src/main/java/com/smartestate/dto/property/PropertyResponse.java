package com.smartestate.dto.property;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PropertyResponse {
    private String id;
    private String title;
    private String slug;
    private Double price;
    private String currency;
    private Integer bedrooms;
    private Integer bathrooms;
    private Double areaSqm;
    private String address;
    private String district;
    private String city;
    private String country;
    private Double lat;
    private Double lng;
    private List<String> images;
    private String listingType;
    private String propertyType;
    private List<String> features;
    private String description;
    private Integer yearBuilt;
    private String energyRating;
    private String ownerId;
}
