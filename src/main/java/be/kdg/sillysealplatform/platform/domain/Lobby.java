package be.kdg.sillysealplatform.platform.domain;

import be.kdg.sillysealplatform.platform.domain.enums.LobbyStatus;
import be.kdg.sillysealplatform.platform.domain.value.Game;
import be.kdg.sillysealplatform.platform.domain.value.LobbyId;
import be.kdg.sillysealplatform.platform.domain.value.LobbyKey;
import be.kdg.sillysealplatform.platform.domain.value.PlayerId;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
public class Lobby {
    private LobbyId id;
    private List<PlayerId> players;
    private Game game;
    private LobbyStatus status;
    private boolean withAi;
    private LobbyKey key;

    private Lobby(LobbyId id, List<PlayerId> players, Game game, LobbyStatus status, boolean withAi, LobbyKey key) {
        this.id = id;
        this.players = players;
        this.game = game;
        this.status = status;
        this.withAi = withAi;
        this.key = key;
    }

    private Lobby(PlayerId player, Game game, LobbyStatus status, boolean withAi, LobbyKey key) {
        this(LobbyId.random(), List.of(player), game, status, withAi, key);
    }

    public static Lobby create(PlayerId playerId, Game game) {
        return new Lobby(playerId, game, LobbyStatus.WAITING, false, LobbyKey.random6());
    }

    public static Lobby rehydrate(LobbyId lobbyId, List<PlayerId> players, Game game, LobbyStatus status, boolean withAi,
                           LobbyKey key) {
        return new Lobby(lobbyId,players, game, status, withAi, key);
    }
}
