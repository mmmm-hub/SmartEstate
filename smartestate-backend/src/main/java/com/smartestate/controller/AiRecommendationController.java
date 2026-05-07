package com.smartestate.controller;

import com.smartestate.dto.AiRecommendationRequest;
import com.smartestate.dto.AiRecommendationResponse;
import com.smartestate.service.GroqAiService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "http://localhost:4200")
public class AiRecommendationController {

    private final GroqAiService groqAiService;

    public AiRecommendationController(GroqAiService groqAiService) {
        this.groqAiService = groqAiService;
    }

    @PostMapping(
            value = "/recommendation",
            produces = "application/json;charset=UTF-8"
    )
    public AiRecommendationResponse recommend(@RequestBody AiRecommendationRequest request) {
        return groqAiService.recommend(request);
    }
}
