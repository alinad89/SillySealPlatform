package be.kdg.sillysealplatform.platform.port.in.dto.command;

import be.kdg.sillysealplatform.platform.domain.value.GameId;

public record AddGameToFavouriteCommand(
        GameId gameId,
        String externalReference
) {
}
