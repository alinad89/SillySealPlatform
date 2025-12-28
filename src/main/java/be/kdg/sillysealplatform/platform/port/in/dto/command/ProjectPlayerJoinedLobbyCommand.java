package be.kdg.sillysealplatform.platform.port.in.dto.command;

import java.util.UUID;

public record ProjectPlayerJoinedLobbyCommand(
        UUID playerId,
        UUID lobbyId,
        UUID lobbyOwnerId
) {
}
