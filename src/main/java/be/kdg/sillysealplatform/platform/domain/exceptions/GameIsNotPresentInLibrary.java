package be.kdg.sillysealplatform.platform.domain.exceptions;

public class GameIsNotPresentInLibrary extends RuntimeException {
    public GameIsNotPresentInLibrary(String message) {
        super(message);
    }
}
