package be.kdg.sillysealplatform.platform.port.out;

import be.kdg.sillysealplatform.platform.domain.lobby.LobbyMembership;
import be.kdg.sillysealplatform.platform.domain.value.LobbyId;
import be.kdg.sillysealplatform.platform.domain.value.PlayerId;

public interface LoadLobbyMembershipPort {
    LobbyMembership loadByPlayerId(PlayerId playerId);
    LobbyMembership loadByLobbyId(LobbyId lobbyId);
}
