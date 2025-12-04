package be.kdg.sillysealplatform.platform.port.out;

import be.kdg.sillysealplatform.platform.domain.LobbyMembership;
import be.kdg.sillysealplatform.platform.domain.value.PlayerId;

public interface LoadLobbyMembershipPort {
    LobbyMembership loadByPlayerId(PlayerId playerId);
}
