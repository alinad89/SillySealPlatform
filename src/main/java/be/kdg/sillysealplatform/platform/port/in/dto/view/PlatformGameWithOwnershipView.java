package be.kdg.sillysealplatform.platform.port.in.dto.view;

import be.kdg.sillysealplatform.platform.domain.value.Game;

public record PlatformGameWithOwnershipView(
        Game game,
        boolean owned
) {
}
