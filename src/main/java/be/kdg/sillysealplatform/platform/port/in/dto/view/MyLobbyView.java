package be.kdg.sillysealplatform.platform.port.in.dto.view;

import be.kdg.sillysealplatform.platform.domain.enums.AiType;
import be.kdg.sillysealplatform.platform.domain.enums.LobbyStatus;

import java.util.List;
import java.util.UUID;

public record MyLobbyView(
        UUID lobbyId,
        String lobbyKey,
        LobbyStatus status,
        AiType aiType,
        GameView game,
        List<PlayerView> otherParticipants,
        boolean isOwner,
        String gameSessionLink,
        List<UUID> playerIds
) {
    public record GameView(
            UUID id,
            String name,
            String thumbnailUrl
    ) {}

    public record PlayerView(
            UUID id,
            String username
    ) {}
}
