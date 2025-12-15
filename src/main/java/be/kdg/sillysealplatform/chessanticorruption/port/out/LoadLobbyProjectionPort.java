package be.kdg.sillysealplatform.chessanticorruption.port.out;

import be.kdg.sillysealplatform.chessanticorruption.domain.LobbyProjection;

import java.util.Optional;
import java.util.UUID;
public interface LoadLobbyProjectionPort {

    Optional<LobbyProjection> findByPlayerIds(UUID playerId1, UUID playerId2);
    Optional<LobbyProjection> findBySessionId(UUID sessionId);
}
