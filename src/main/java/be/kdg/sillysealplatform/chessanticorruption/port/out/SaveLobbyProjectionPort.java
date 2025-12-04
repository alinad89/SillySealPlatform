package be.kdg.sillysealplatform.chessanticorruption.port.out;

import be.kdg.sillysealplatform.chessanticorruption.domain.LobbyProjection;

import java.util.UUID;
public interface SaveLobbyProjectionPort {
    void save(LobbyProjection lobbyProjection);
    void deleteByLobbyId(UUID lobbyId);
}
