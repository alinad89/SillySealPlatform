package be.kdg.sillysealplatform.platform.port.in.command;

import be.kdg.sillysealplatform.platform.domain.value.GameId;

public record RemoveGameFromFavouriteCommand(
        GameId gameId,
        String externalReference
) {
}
