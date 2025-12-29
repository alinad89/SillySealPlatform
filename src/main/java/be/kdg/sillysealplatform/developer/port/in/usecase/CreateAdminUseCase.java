package be.kdg.sillysealplatform.developer.port.in.usecase;

import be.kdg.sillysealplatform.developer.domain.Administrator;
import be.kdg.sillysealplatform.developer.port.in.dto.command.CreateAdminCommand;

public interface CreateAdminUseCase {
    Administrator createAdministrator(CreateAdminCommand command);
}
