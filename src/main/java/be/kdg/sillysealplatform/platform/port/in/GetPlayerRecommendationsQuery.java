package be.kdg.sillysealplatform.platform.port.in;

import be.kdg.sillysealplatform.platform.adapter.out.dto.RecommendationResponse;
import be.kdg.sillysealplatform.platform.port.in.query.FindPlayerRecommendationsQuery;

public interface GetPlayerRecommendationsQuery {
    RecommendationResponse handle(FindPlayerRecommendationsQuery query);
}
