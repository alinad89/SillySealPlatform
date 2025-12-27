package be.kdg.sillysealplatform.developer.port.in;

import be.kdg.sillysealplatform.developer.domain.Administrator;
import be.kdg.sillysealplatform.developer.port.in.command.CreateAdminCommand;

public interface CreateAdminUseCase {
    Administrator createAdministrator(CreateAdminCommand command);
}
