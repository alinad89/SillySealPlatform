package be.kdg.sillysealplatform.developer.port.out;

import be.kdg.sillysealplatform.developer.domain.Developer;
import be.kdg.sillysealplatform.developer.domain.value.id.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.value.id.ExternalUserReference;

import java.util.Optional;

public interface LoadDeveloperPort {
    Optional<Developer> findById(DeveloperId id);
    Optional<Developer> findByEmail(String email);
    Optional<Developer> findByExternalReference(ExternalUserReference externalReference);
}
