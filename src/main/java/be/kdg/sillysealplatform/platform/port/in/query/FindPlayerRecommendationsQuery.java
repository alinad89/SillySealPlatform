package be.kdg.sillysealplatform.platform.port.in.query;

import java.util.UUID;

public record FindPlayerRecommendationsQuery(
        UUID playerId
) {
}
