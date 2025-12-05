package be.kdg.sillysealplatform.platform.port.out;

import be.kdg.sillysealplatform.platform.domain.lobby.LobbyMembership;

public interface SaveLobbyMembershipPort {
    LobbyMembership save(LobbyMembership lobbyMembership);
}
