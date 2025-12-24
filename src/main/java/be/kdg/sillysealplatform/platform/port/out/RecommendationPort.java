package be.kdg.sillysealplatform.platform.port.out;

import be.kdg.sillysealplatform.platform.adapter.out.dto.RecommendationResponse;

import java.util.UUID;

public interface RecommendationPort {
    RecommendationResponse getRecommendationsForPlayer(UUID playerId);
}
