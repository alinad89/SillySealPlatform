package be.kdg.sillysealplatform.platform.port.in;

import be.kdg.sillysealplatform.platform.domain.lobby.LobbyMembership;

import java.util.Optional;

public interface GetMyLobbyQuery {
    Optional<LobbyMembership> getMyLobby(String subjectId);
}
