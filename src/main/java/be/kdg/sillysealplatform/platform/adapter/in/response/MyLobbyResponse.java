package be.kdg.sillysealplatform.platform.adapter.in.response;

import be.kdg.sillysealplatform.platform.domain.enums.AiType;
import be.kdg.sillysealplatform.platform.domain.enums.LobbyStatus;
import be.kdg.sillysealplatform.platform.port.in.dto.view.MyLobbyView;

import java.util.List;
import java.util.UUID;

public record MyLobbyResponse(
        UUID lobbyId,
        String lobbyKey,
        LobbyStatus status,
        AiType aiType,
        GameResponse game,
        List<PlayerResponse> otherParticipants,
        boolean isOwner,
        String gameSessionLink,
        List<UUID> playerIds
) {
    public record GameResponse(
            UUID id,
            String name,
            String thumbnailUrl
    ) {}

    public record PlayerResponse(
            UUID id,
            String username
    ) {}

    public static MyLobbyResponse fromView(MyLobbyView view) {
        if (view == null) {
            return null;
        }

        var game = new GameResponse(
                view.game().id(),
                view.game().name(),
                view.game().thumbnailUrl()
        );

        var participants = view.otherParticipants().stream()
                .map(p -> new PlayerResponse(p.id(), p.username()))
                .toList();

        return new MyLobbyResponse(
                view.lobbyId(),
                view.lobbyKey(),
                view.status(),
                view.aiType(),
                game,
                participants,
                view.isOwner(),
                view.gameSessionLink(),
                view.playerIds()
        );
    }
}
