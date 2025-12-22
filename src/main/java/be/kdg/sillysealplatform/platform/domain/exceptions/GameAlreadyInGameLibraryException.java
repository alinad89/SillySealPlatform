package be.kdg.sillysealplatform.platform.domain.exceptions;

public class GameAlreadyInGameLibraryException extends RuntimeException {
    public GameAlreadyInGameLibraryException(String message) {
        super(message);
    }
}
