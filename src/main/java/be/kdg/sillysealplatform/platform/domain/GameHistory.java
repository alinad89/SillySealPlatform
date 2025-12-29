package be.kdg.sillysealplatform.platform.domain;

import be.kdg.sillysealplatform.platform.domain.enums.GameResult;
import be.kdg.sillysealplatform.platform.domain.exceptions.SessionNotFoundException;
import be.kdg.sillysealplatform.platform.domain.value.GameHistoryId;
import be.kdg.sillysealplatform.platform.domain.value.GameSessionId;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class GameHistory {
    private GameHistoryId id;
    private List<GameSession> sessions;

    private GameHistory(GameHistoryId id, List<GameSession> sessions) {
        this.id = id;
        this.sessions = sessions;
    }

    private GameHistory() {
        this(GameHistoryId.generate(), new ArrayList<>());
    }

    public static GameHistory create() {
        return new GameHistory();
    }

    public static GameHistory rehydrate(GameHistoryId id, List<GameSession> sessions) {
        return new GameHistory(id, sessions);
    }

    public GameSession getGameSessionById(GameSessionId id) {
        return sessions.stream().filter(session -> session.getId().equals(id)).findFirst().orElseThrow(
                () -> new SessionNotFoundException("Session with this id is not found")
        );
    }

    public void addSession(GameResult result) {
        var createdSession = GameSession.create(result);
        this.sessions.add(createdSession);
    }
}
