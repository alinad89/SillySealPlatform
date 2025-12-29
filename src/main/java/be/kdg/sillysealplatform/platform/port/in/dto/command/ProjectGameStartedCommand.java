package be.kdg.sillysealplatform.platform.port.in.dto.command;

import be.kdg.sillysealplatform.platform.domain.value.LobbyId;


public record ProjectGameStartedCommand(
        String sessionId,
        LobbyId lobbyId
) {
}
