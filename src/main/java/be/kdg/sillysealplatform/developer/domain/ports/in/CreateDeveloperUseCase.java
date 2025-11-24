package be.kdg.sillysealplatform.developer.domain.ports.in;

import be.kdg.sillysealplatform.developer.domain.Developer;
import be.kdg.sillysealplatform.developer.domain.ports.in.command.CreateDeveloperCommand;

import java.util.UUID;

public interface CreateDeveloperUseCase {
    Developer createDeveloper(CreateDeveloperCommand command);
}
