package be.kdg.sillysealplatform.developer.domain.exception;

import be.kdg.sillysealplatform.developer.domain.value.id.AdministratorId;

public class AdminNotFoundException extends RuntimeException {
    public AdminNotFoundException(AdministratorId id) {
        super("Admin " + id + " not found");
    }
}
