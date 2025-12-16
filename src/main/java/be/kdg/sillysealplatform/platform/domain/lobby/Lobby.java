package be.kdg.sillysealplatform.platform.domain.lobby;

import be.kdg.sillysealplatform.platform.domain.enums.LobbyStatus;
import be.kdg.sillysealplatform.platform.domain.value.Game;
import be.kdg.sillysealplatform.platform.domain.value.LobbyId;
import be.kdg.sillysealplatform.platform.domain.value.LobbyKey;
import lombok.Getter;

@Getter
public class Lobby {
    private LobbyId id;
    private Game game;
    private LobbyStatus status;
    private boolean withAi;
    private LobbyKey key;

    private Lobby(LobbyId id, Game game, LobbyStatus status, boolean withAi, LobbyKey key) {
        this.id = id;
        this.game = game;
        this.status = status;
        this.withAi = withAi;
        this.key = key;
    }

    private Lobby(Game game, LobbyStatus status, boolean withAi, LobbyKey key) {
        this(LobbyId.random(), game, status, withAi, key);
    }

    protected static Lobby create(Game game) {
        return new Lobby(game, LobbyStatus.WAITING, false, LobbyKey.random6());
    }

    public static Lobby rehydrate(LobbyId lobbyId, Game game, LobbyStatus status, boolean withAi,
                           LobbyKey key) {
        return new Lobby(lobbyId, game, status, withAi, key);
    }

    protected void startGame() {
        this.status = LobbyStatus.READY;
    }
    protected void markAsInGame() {
        this.status = LobbyStatus.IN_GAME;
    }
    protected void markAsFinished() {
        this.status = LobbyStatus.FINISHED;
    }

    protected void setPveMode() {
        this.withAi = true;
    }
    protected void setPvpMode() {
        this.withAi = false;
    }
}
