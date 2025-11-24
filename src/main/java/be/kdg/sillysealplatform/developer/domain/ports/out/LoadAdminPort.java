package be.kdg.sillysealplatform.developer.domain.ports.out;

import be.kdg.sillysealplatform.developer.domain.Administrator;
import be.kdg.sillysealplatform.developer.domain.AdministratorId;

import java.util.Optional;

public interface LoadAdminPort {
    Optional<Administrator> findById(AdministratorId id);
}
