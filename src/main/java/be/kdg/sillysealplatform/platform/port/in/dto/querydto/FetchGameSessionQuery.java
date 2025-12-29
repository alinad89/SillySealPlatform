package be.kdg.sillysealplatform.platform.port.in.dto.querydto;

import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.domain.value.GameSessionId;

public record FetchGameSessionQuery(
        String externalReference,
        GameId gameId,
        GameSessionId gameSessionId
) {
}
