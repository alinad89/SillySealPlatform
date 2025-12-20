package be.kdg.sillysealplatform.platform.port.in.command;

import be.kdg.sillysealplatform.platform.domain.value.GameId;

public record CreatePurchaseSessionCommand(
        GameId gameId,
        String sub
) {
}
