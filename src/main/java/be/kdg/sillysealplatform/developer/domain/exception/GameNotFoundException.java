package be.kdg.sillysealplatform.developer.domain.exception;

import be.kdg.sillysealplatform.developer.domain.value.id.GameId;

public class GameNotFoundException extends RuntimeException {
    public GameNotFoundException(GameId id) {
        super("Game " + id + " not found");
    }
}
