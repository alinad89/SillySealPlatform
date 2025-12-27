package be.kdg.sillysealplatform.developer.port.in;

import be.kdg.sillysealplatform.developer.domain.Developer;
import be.kdg.sillysealplatform.developer.port.in.command.CreateDeveloperCommand;

public interface CreateDeveloperUseCase {
    Developer createDeveloper(CreateDeveloperCommand command);
}
