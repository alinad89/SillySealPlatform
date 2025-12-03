package be.kdg.sillysealplatform.platform.port.in.command;

import be.kdg.sillysealplatform.platform.domain.value.PlayerId;

public record StartGameCommand(
        PlayerId playerId
) {
}
