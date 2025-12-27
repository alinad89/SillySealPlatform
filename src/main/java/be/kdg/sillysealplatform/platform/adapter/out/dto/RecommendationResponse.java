package be.kdg.sillysealplatform.platform.adapter.out.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record RecommendationResponse(
        @JsonProperty("player_id") String playerId,
        List<RecommendationItem> recommendations
) {
}
