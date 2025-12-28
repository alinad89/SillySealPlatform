package be.kdg.sillysealplatform.platform.port.in.dto.command;

import be.kdg.sillysealplatform.platform.domain.value.LobbyId;
import be.kdg.sillysealplatform.platform.domain.value.SessionResult;

import java.util.List;

public record ProjectGameEndedCommand(
        String sessionId,
        LobbyId lobbyId,
        List<SessionResult> sessionResults
) {
}
