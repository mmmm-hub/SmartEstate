package com.smartestate.service;

import com.smartestate.dto.AiRecommendationRequest;
import com.smartestate.dto.AiRecommendationResponse;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class GroqAiService {

    private static final String NO_RECOMMENDATION_MESSAGE =
            "Désolé, aucune recommandation n'a pu être générée pour le moment.";
    private static final String FALLBACK_MESSAGE =
            "Désolé, le service IA est temporairement indisponible. Veuillez réessayer plus tard.";

    private final WebClient webClient;

    @Value("${groq.api.key}")
    private String apiKey;

    @Value("${groq.api.url}")
    private String apiUrl;

    @Value("${groq.model}")
    private String model;

    public GroqAiService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.build();
    }

    public AiRecommendationResponse recommend(AiRecommendationRequest request) {
        try {
            String prompt = buildPrompt(request);
            Map<String, Object> payload = Map.of(
                    "model", model,
                    "messages", List.of(
                            Map.of(
                                    "role", "system",
                                    "content", "Tu es un assistant immobilier intelligent pour l'application SmartEstate. Réponds en français clair, professionnel et utile."
                            ),
                            Map.of(
                                    "role", "user",
                                    "content", prompt
                            )
                    ),
                    "temperature", 0.4,
                    "max_tokens", 500
            );

            Map<String, Object> response = webClient.post()
                    .uri(apiUrl)
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey)
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(payload)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            if (response == null) {
                return new AiRecommendationResponse(NO_RECOMMENDATION_MESSAGE);
            }

            String content = extractContent(response);
            if (content == null || content.isBlank()) {
                return new AiRecommendationResponse(NO_RECOMMENDATION_MESSAGE);
            }
            return new AiRecommendationResponse(content.trim());
        } catch (Exception ex) {
            return new AiRecommendationResponse(FALLBACK_MESSAGE);
        }
    }

    private String buildPrompt(AiRecommendationRequest request) {
        return """
                Fournis une recommandation immobilière adaptée pour un utilisateur SmartEstate.
                Prends en compte les critères suivants :
                - Budget : %s
                - Ville : %s
                - Type de bien : %s
                - Objectif : %s
                - Nombre de pièces : %s
                - Surface souhaitée : %s
                - Message utilisateur : %s

                Réponds en français avec :
                1) Un profil de recherche résumé
                2) 3 recommandations concrètes de quartiers/types de biens
                3) Conseils pratiques de négociation/visite
                """.formatted(
                request.getBudget(),
                safeValue(request.getCity()),
                safeValue(request.getType()),
                safeValue(request.getPurpose()),
                safeValue(request.getRooms()),
                safeValue(request.getSurface()),
                safeValue(request.getUserMessage())
        );
    }

    private String safeValue(Object value) {
        return value == null ? "Non précisé" : String.valueOf(value);
    }

    @SuppressWarnings("unchecked")
    private String extractContent(Map<String, Object> response) {
        Object choicesObj = response.get("choices");
        if (!(choicesObj instanceof List<?> choices) || choices.isEmpty()) {
            return null;
        }

        Object firstChoice = choices.get(0);
        if (!(firstChoice instanceof Map<?, ?> firstChoiceMap)) {
            return null;
        }

        Object messageObj = firstChoiceMap.get("message");
        if (!(messageObj instanceof Map<?, ?> messageMap)) {
            return null;
        }

        Object contentObj = messageMap.get("content");
        return contentObj == null ? null : String.valueOf(contentObj);
    }
}
