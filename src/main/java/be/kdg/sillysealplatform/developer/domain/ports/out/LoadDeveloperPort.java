package be.kdg.sillysealplatform.developer.domain.ports.out;

import be.kdg.sillysealplatform.developer.domain.Developer;
import be.kdg.sillysealplatform.developer.domain.DeveloperId;

import java.util.Optional;
import java.util.UUID;

public interface LoadDeveloperPort {
    Optional<Developer> findById(DeveloperId id);
    Optional<Developer> findByEmail(String email);
}
