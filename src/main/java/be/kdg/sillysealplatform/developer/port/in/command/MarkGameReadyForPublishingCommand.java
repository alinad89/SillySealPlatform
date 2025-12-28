package be.kdg.sillysealplatform.developer.port.in.command;

import be.kdg.sillysealplatform.developer.domain.value.id.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.value.id.GameId;

public record MarkGameReadyForPublishingCommand(
        GameId gameId,
        DeveloperId developerId
) {
}
