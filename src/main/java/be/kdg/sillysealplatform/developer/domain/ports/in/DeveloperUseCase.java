package be.kdg.sillysealplatform.developer.domain.ports.in;

import be.kdg.sillysealplatform.developer.domain.Developer;
import be.kdg.sillysealplatform.developer.domain.commands.CreateDeveloperCommand;

import java.util.UUID;

public interface DeveloperUseCase {
    Developer createDeveloper(CreateDeveloperCommand command);
    Developer getDeveloperById(UUID id);
    Developer getDeveloperByEmail(String email);
}
