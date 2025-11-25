package be.kdg.sillysealplatform.developer.ports.in;

import be.kdg.sillysealplatform.developer.ports.in.command.EditGameCommand;

public interface EditGameUseCase {
    void editGame(EditGameCommand command);
}
