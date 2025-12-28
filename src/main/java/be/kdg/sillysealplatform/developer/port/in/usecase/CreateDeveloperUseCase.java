package be.kdg.sillysealplatform.developer.port.in.usecase;

import be.kdg.sillysealplatform.developer.domain.Developer;
import be.kdg.sillysealplatform.developer.port.in.dto.command.CreateDeveloperCommand;

public interface CreateDeveloperUseCase {
    Developer createDeveloper(CreateDeveloperCommand command);
}
