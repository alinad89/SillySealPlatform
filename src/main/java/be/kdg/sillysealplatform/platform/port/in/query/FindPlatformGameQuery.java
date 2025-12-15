package be.kdg.sillysealplatform.platform.port.in.query;

import be.kdg.sillysealplatform.platform.domain.value.GameId;

public record FindPlatformGameQuery(
        GameId id
) {
}
