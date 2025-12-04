package be.kdg.sillysealplatform.chessanticorruption.port.in;

import java.util.List;
import java.util.UUID;

public interface LobbyReadyProjector {
    void project(UUID lobbyId, List<UUID> playerIds);
}
