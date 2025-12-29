package be.kdg.sillysealplatform.platform.port.in.usecase;

import be.kdg.sillysealplatform.platform.port.in.dto.command.AddGameToGameLibraryCommand;

public interface AddGameToGameLibraryUseCase {
    void handle(AddGameToGameLibraryCommand command);
}
