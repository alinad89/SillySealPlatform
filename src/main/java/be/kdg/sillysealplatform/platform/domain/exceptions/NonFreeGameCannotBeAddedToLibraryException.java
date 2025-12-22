package be.kdg.sillysealplatform.platform.domain.exceptions;

public class NonFreeGameCannotBeAddedToLibraryException extends RuntimeException {
    public NonFreeGameCannotBeAddedToLibraryException(String message) {
        super(message);
    }
}
