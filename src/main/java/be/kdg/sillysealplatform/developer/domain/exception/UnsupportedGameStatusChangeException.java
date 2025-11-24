package be.kdg.sillysealplatform.developer.domain.exception;

import be.kdg.sillysealplatform.developer.domain.GameStatus;

public class UnsupportedGameStatusChangeException extends RuntimeException {

    public UnsupportedGameStatusChangeException(GameStatus status) {
        super("Unsupported status change: " + status);
    }
}
