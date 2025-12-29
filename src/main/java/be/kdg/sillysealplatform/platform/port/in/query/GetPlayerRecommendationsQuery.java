package be.kdg.sillysealplatform.platform.port.in.query;

import be.kdg.sillysealplatform.platform.adapter.out.dto.RecommendationResponse;
import be.kdg.sillysealplatform.platform.port.in.dto.querydto.FindPlayerRecommendationsQuery;

public interface GetPlayerRecommendationsQuery {
    RecommendationResponse handle(FindPlayerRecommendationsQuery query);
}
