package be.kdg.sillysealplatform.developer.domain.exception;

import be.kdg.sillysealplatform.developer.domain.value.id.DeveloperId;

public class DeveloperNotFoundException extends RuntimeException {

    public DeveloperNotFoundException(DeveloperId id) {
        super("Developer not found with id: " + id.id());
    }

    public DeveloperNotFoundException(String email) {
        super("Developer not found with email: " + email);
    }
}
