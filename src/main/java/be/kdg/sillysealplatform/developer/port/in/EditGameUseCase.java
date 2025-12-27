package be.kdg.sillysealplatform.developer.port.in;

import be.kdg.sillysealplatform.developer.port.in.command.EditGameCommand;

public interface EditGameUseCase {
    void editGame(EditGameCommand command);
}
