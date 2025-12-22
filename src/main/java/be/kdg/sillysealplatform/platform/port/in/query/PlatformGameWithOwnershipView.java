package be.kdg.sillysealplatform.platform.port.in.query;

import be.kdg.sillysealplatform.platform.domain.value.Game;

public record PlatformGameWithOwnershipView(
        Game game,
        boolean owned
) {
}
