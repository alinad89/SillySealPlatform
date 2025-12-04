package be.kdg.sillysealplatform.platform.port.out;

import be.kdg.sillysealplatform.platform.domain.lobby.Lobby;

public interface SaveLobbyPort {
    Lobby save(Lobby lobby);
}
