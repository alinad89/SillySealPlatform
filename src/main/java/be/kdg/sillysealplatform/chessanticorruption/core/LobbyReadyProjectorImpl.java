package be.kdg.sillysealplatform.chessanticorruption.core;

import be.kdg.sillysealplatform.chessanticorruption.domain.LobbyProjection;
import be.kdg.sillysealplatform.chessanticorruption.port.in.LobbyReadyProjector;
import be.kdg.sillysealplatform.chessanticorruption.port.out.SaveLobbyProjectionPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LobbyReadyProjectorImpl implements LobbyReadyProjector {

    private final List<SaveLobbyProjectionPort> saveLobbyProjectionPorts;

    @Override
    public void project(UUID lobbyId, List<UUID> playerIds) {
        LobbyProjection projection = new LobbyProjection(lobbyId, playerIds);
        saveLobbyProjectionPorts.forEach(port -> port.save(projection));
    }
}
