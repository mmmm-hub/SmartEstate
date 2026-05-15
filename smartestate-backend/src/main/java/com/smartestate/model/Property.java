package com.smartestate.model;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "properties")
public class Property {
    @Id
    private String id;

    private String title;

    @Indexed(unique = true)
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

    @Builder.Default
    private List<String> images = new ArrayList<>();

    private String listingType;
    private String propertyType;

    @Builder.Default
    private List<String> features = new ArrayList<>();

    private String description;
    private Integer yearBuilt;
    private String energyRating;
    private String ownerId;
}
