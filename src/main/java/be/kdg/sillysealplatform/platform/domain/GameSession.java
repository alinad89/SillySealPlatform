package be.kdg.sillysealplatform.platform.domain;

import be.kdg.sillysealplatform.platform.domain.enums.GameResult;
import be.kdg.sillysealplatform.platform.domain.value.GameSessionId;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class GameSession {
    GameSessionId id;
    LocalDateTime date;
    GameResult result;

    private GameSession(GameSessionId id, LocalDateTime date, GameResult result) {
        this.id = id;
        this.date = date;
        this.result = result;
    }

    public static GameSession rehydrate(GameSessionId id, LocalDateTime date, GameResult result) {
        return new GameSession(id, date, result);
    }

    private GameSession(GameResult result) {
        this(GameSessionId.generate(), LocalDateTime.now(), result);
    }

    public static GameSession create(GameResult result) {
        return new GameSession(result);
    }
}
