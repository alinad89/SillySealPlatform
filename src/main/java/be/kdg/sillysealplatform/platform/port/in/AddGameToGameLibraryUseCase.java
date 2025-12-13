package be.kdg.sillysealplatform.platform.port.in;

import be.kdg.sillysealplatform.platform.port.in.command.AddGameToGameLibraryCommand;

public interface AddGameToGameLibraryUseCase {
    void handle(AddGameToGameLibraryCommand command);
}
