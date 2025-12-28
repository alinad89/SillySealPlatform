package be.kdg.sillysealplatform.developer.domain.exception;

import be.kdg.sillysealplatform.developer.domain.value.id.GameId;
import be.kdg.sillysealplatform.developer.domain.GameStatus;

public class AchievementRemovalNotAllowedException extends RuntimeException {
    public AchievementRemovalNotAllowedException(GameId id, GameStatus status) {
        super("Cannot remove achievement from game %s when status is %s"
                .formatted(id.id(), status));
    }}
