package be.kdg.sillysealplatform.platform.domain.exceptions;

public class PlayerAlreadyInLobbyException extends RuntimeException {
    public PlayerAlreadyInLobbyException(String message) {
        super(message);
    }
}
