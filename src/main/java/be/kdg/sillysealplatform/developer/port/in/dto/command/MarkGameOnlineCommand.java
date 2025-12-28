package be.kdg.sillysealplatform.developer.port.in.dto.command;

import be.kdg.sillysealplatform.developer.domain.value.id.AdministratorId;
import be.kdg.sillysealplatform.developer.domain.value.id.GameId;

public record MarkGameOnlineCommand(
        GameId gameId,
        AdministratorId adminId
) {
}
