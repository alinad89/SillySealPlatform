package be.kdg.sillysealplatform.developer.domain.ports.in.command;

import be.kdg.sillysealplatform.developer.domain.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.GameId;

public record MarkGameReadyForPublishingCommand(
        GameId gameId,
        DeveloperId developerId
) {
}
