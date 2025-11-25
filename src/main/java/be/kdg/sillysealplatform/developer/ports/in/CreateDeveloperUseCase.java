package be.kdg.sillysealplatform.developer.ports.in;

import be.kdg.sillysealplatform.developer.domain.Developer;
import be.kdg.sillysealplatform.developer.ports.in.command.CreateDeveloperCommand;

public interface CreateDeveloperUseCase {
    Developer createDeveloper(CreateDeveloperCommand command);
}
