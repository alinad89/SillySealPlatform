package be.kdg.sillysealplatform.platform.domain.exceptions;

public class PlayerIsNotInLobbyException extends RuntimeException {
    public PlayerIsNotInLobbyException(String message) {
        super(message);
    }
}
