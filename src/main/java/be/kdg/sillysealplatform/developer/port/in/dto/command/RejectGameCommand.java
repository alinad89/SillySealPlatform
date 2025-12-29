package be.kdg.sillysealplatform.developer.port.in.dto.command;

import be.kdg.sillysealplatform.developer.domain.value.id.ExternalUserReference;
import be.kdg.sillysealplatform.developer.domain.value.id.GameId;

public record RejectGameCommand(
        GameId gameId,
        ExternalUserReference adminReference
) {
}
