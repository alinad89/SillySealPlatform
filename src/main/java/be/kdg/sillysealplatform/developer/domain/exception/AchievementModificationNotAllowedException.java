package be.kdg.sillysealplatform.developer.domain.exception;

import be.kdg.sillysealplatform.developer.domain.value.id.GameId;
import be.kdg.sillysealplatform.developer.domain.GameStatus;

public class AchievementModificationNotAllowedException extends RuntimeException {
    public AchievementModificationNotAllowedException(GameId gameId, GameStatus status) {
        super("Cannot modify achievements for game " + gameId.id() +
                " when status is " + status + ". Achievements are only allowed in IN_DEVELOPMENT.");
    }
    }