package be.kdg.sillysealplatform.platform.domain.exceptions;

import be.kdg.sillysealplatform.platform.domain.value.GameId;

public class GameNotFoundException extends RuntimeException {
    public GameNotFoundException(GameId id) {
        super("Game %s not found on platform (is it marked ONLINE?)".formatted(id.id()));
    }
}
