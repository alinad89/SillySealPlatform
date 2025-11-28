package be.kdg.sillysealplatform.developer.domain.exception;

import be.kdg.sillysealplatform.developer.domain.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.GameId;

public class GameAccessNotAllowedException extends RuntimeException {
    public GameAccessNotAllowedException(GameId gameId, DeveloperId requester) {
        super("Developer %s is not allowed to access game %s"
                .formatted(requester.id(), gameId.id()));
    }
}
