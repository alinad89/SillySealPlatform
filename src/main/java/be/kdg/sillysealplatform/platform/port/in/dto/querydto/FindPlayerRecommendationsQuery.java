package be.kdg.sillysealplatform.platform.port.in.dto.querydto;

import java.util.UUID;

public record FindPlayerRecommendationsQuery(
        UUID playerId
) {
}
