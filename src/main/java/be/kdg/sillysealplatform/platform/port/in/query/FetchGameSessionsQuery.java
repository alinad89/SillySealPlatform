package be.kdg.sillysealplatform.platform.port.in.query;

import be.kdg.sillysealplatform.platform.domain.value.GameId;

public record FetchGameSessionsQuery(
        String externalReference,
        GameId gameId
) {
}
