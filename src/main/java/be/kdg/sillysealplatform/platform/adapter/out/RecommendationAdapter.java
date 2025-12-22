package be.kdg.sillysealplatform.platform.adapter.out;

import be.kdg.sillysealplatform.platform.adapter.out.dto.RecommendationResponse;
import be.kdg.sillysealplatform.platform.port.out.RecommendationPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class RecommendationAdapter implements RecommendationPort {
    private final RestClient recommendationServiceClient;

    @Override
    public RecommendationResponse getRecommendationsForPlayer(UUID playerId) {
        log.debug("Fetching recommendations for player {}", playerId);

        return recommendationServiceClient.get()
                .uri("/recommendations/{playerId}", playerId)
                .retrieve()
                .body(RecommendationResponse.class);
    }
}
