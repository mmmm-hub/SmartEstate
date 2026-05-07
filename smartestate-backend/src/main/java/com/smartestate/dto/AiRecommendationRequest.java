package com.smartestate.dto;

import lombok.Data;

@Data
public class AiRecommendationRequest {
    private double budget;
    private String city;
    private String type;
    private String purpose;
    private Integer rooms;
    private Double surface;
    private String userMessage;
}
