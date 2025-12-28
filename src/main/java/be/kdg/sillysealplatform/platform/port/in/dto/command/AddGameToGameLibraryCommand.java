package be.kdg.sillysealplatform.platform.port.in.dto.command;

import be.kdg.sillysealplatform.platform.domain.value.GameId;

import java.util.UUID;

public record AddGameToGameLibraryCommand(
        GameId gameId,
        String externalReference
) {
}
