package be.kdg.sillysealplatform.platform.port.in.dto.command;

import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.domain.value.PlayerId;

public record ConfirmGamePurchaseCommand(
        PlayerId playerId,
        GameId gameId
) {
}
