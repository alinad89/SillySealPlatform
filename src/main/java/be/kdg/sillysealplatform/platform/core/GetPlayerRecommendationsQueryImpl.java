package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.adapter.out.dto.RecommendationResponse;
import be.kdg.sillysealplatform.platform.port.in.query.GetPlayerRecommendationsQuery;
import be.kdg.sillysealplatform.platform.port.in.dto.querydto.FindPlayerRecommendationsQuery;
import be.kdg.sillysealplatform.platform.port.out.RecommendationPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetPlayerRecommendationsQueryImpl implements GetPlayerRecommendationsQuery {
    private final RecommendationPort recommendationPort;

    @Override
    public RecommendationResponse handle(FindPlayerRecommendationsQuery query) {
        return recommendationPort.getRecommendationsForPlayer(query.playerId());
    }
}
