package be.kdg.sillysealplatform.platform.port.in.dto.querydto;

import be.kdg.sillysealplatform.platform.domain.value.GameId;

public record FetchGameSessionsQuery(
        String externalReference,
        GameId gameId
) {
}
