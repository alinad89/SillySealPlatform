package be.kdg.sillysealplatform.platform.port.in.command;

import be.kdg.sillysealplatform.platform.domain.value.LobbyId;

public record ProjectGameEndedCommand(
        String sessionId,
        LobbyId lobbyId
) {
}
