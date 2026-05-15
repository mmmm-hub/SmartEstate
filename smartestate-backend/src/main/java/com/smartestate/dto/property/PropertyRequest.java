package com.smartestate.dto.property;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class PropertyRequest {
    @NotBlank
    private String title;

    private String slug;

    @NotNull
    @Positive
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
}
