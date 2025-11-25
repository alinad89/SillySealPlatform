package be.kdg.sillysealplatform.developer.ports.in.command;

import be.kdg.sillysealplatform.developer.domain.AdministratorId;
import be.kdg.sillysealplatform.developer.domain.GameId;

public record MarkGameOnlineCommand(
        GameId gameId,
        AdministratorId adminId
) {
}
