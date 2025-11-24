package be.kdg.sillysealplatform.platform.domain;

import be.kdg.sillysealplatform.platform.domain.enums.LobbyStatus;
import be.kdg.sillysealplatform.platform.domain.value.Game;

import java.util.List;
import java.util.UUID;

public class Lobby {
    private UUID id;
//    private final List<Player> players;
    private Game game;
    private LobbyStatus status;
}
