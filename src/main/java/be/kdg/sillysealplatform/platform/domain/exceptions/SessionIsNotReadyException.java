package be.kdg.sillysealplatform.platform.domain.exceptions;

public class SessionIsNotReadyException extends RuntimeException {
    public SessionIsNotReadyException(String message) {
        super(message);
    }
}
