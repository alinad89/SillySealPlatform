package be.kdg.sillysealplatform.developer.domain.exception;

import be.kdg.sillysealplatform.developer.domain.value.id.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.value.id.GameId;

public class GameAccessNotAllowedException extends RuntimeException {
    public GameAccessNotAllowedException(GameId gameId, DeveloperId requester) {
        super("Developer %s is not allowed to access game %s"
                .formatted(requester.id(), gameId.id()));
    }
}
