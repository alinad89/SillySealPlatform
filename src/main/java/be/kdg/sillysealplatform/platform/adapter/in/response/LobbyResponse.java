package be.kdg.sillysealplatform.platform.adapter.in.response;

import java.util.List;

public record LobbyResponse(
        String lobbyId,
        String key,
        String gameId,
        String gameName,
        String status,
        List<ParticipantDto> otherParticipants,
        boolean isOwner,
        String gameSessionLink,
        List<String> playerIds
) {
}
