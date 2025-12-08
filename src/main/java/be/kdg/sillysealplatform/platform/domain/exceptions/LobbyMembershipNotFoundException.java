package be.kdg.sillysealplatform.platform.domain.exceptions;

import be.kdg.sillysealplatform.platform.domain.value.LobbyId;
import be.kdg.sillysealplatform.platform.domain.value.PlayerId;

public class LobbyMembershipNotFoundException extends RuntimeException {
    public LobbyMembershipNotFoundException(PlayerId playerId) {
        super("Lobby membership not found for player %s.".formatted(playerId.id()));
    }

    public LobbyMembershipNotFoundException(LobbyId lobbyId) {
        super("Lobby membership not found for lobby %s.".formatted(lobbyId.id()));
    }
}
