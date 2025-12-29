package be.kdg.sillysealplatform.developer.port.out;

import be.kdg.sillysealplatform.developer.domain.Administrator;
import be.kdg.sillysealplatform.developer.domain.value.id.AdministratorId;

import java.util.Optional;

public interface LoadAdminPort {
    Optional<Administrator> findById(AdministratorId id);
}
