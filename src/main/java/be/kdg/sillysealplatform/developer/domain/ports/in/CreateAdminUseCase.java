package be.kdg.sillysealplatform.developer.domain.ports.in;

import be.kdg.sillysealplatform.developer.domain.Administrator;
import be.kdg.sillysealplatform.developer.domain.ports.in.command.CreateAdminCommand;

public interface CreateAdminUseCase {
    Administrator createAdministrator(CreateAdminCommand command);
}
