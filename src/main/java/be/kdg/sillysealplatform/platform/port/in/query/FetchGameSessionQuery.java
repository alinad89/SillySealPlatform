package be.kdg.sillysealplatform.platform.port.in.query;

import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.domain.value.GameSessionId;

public record FetchGameSessionQuery(
        String externalReference,
        GameId gameId,
        GameSessionId gameSessionId
) {
}
