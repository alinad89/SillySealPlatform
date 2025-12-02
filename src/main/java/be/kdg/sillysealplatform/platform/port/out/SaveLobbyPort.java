package be.kdg.sillysealplatform.platform.port.out;

import be.kdg.sillysealplatform.platform.domain.Lobby;

public interface SaveLobbyPort {
    Lobby save(Lobby lobby);
}
