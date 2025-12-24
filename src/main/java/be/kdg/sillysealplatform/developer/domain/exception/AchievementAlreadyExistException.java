package be.kdg.sillysealplatform.developer.domain.exception;

public class AchievementAlreadyExistException extends RuntimeException {
    public AchievementAlreadyExistException(String message) {
        super(message);
    }
}
