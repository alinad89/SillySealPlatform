package be.kdg.sillysealplatform.platform.domain.exceptions;

public class InvalidLobbyPlayerAmountForTwoPlayerGameException extends RuntimeException {
    public InvalidLobbyPlayerAmountForTwoPlayerGameException(String message) {
        super(message);
    }
}
