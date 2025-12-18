package be.kdg.sillysealplatform.platform.domain.lobby;

import be.kdg.sillysealplatform.common.events.SelfPlayDifficulty;
import be.kdg.sillysealplatform.platform.domain.enums.AiType;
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
    private AiType aiType;
    private SelfPlayDifficulty aiDifficulty;
    private LobbyKey key;

    private Lobby(LobbyId id, Game game, LobbyStatus status, AiType aiType, SelfPlayDifficulty aiDifficulty, LobbyKey key) {
        this.id = id;
        this.game = game;
        this.status = status;
        this.aiType = aiType;
        this.aiDifficulty = aiDifficulty;
        this.key = key;
    }

    private Lobby(Game game, LobbyStatus status, AiType aiType, SelfPlayDifficulty aiDifficulty, LobbyKey key) {
        this(LobbyId.random(), game, status, aiType, aiDifficulty, key);
    }

    protected static Lobby create(Game game, AiType aiType, SelfPlayDifficulty aiDifficulty) {
        return new Lobby(game, LobbyStatus.WAITING, aiType, aiDifficulty, LobbyKey.random6());
    }

    public static Lobby rehydrate(LobbyId lobbyId, Game game, LobbyStatus status, AiType aiType,
                           SelfPlayDifficulty aiDifficulty, LobbyKey key) {
        return new Lobby(lobbyId, game, status, aiType, aiDifficulty, key);
    }

    protected void startGame() {
        this.status = LobbyStatus.READY;
    }
    protected void markAsInGame() {
        this.status = LobbyStatus.IN_GAME;
    }
}
