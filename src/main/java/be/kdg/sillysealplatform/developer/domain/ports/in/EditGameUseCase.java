package be.kdg.sillysealplatform.developer.domain.ports.in;

import be.kdg.sillysealplatform.developer.domain.ports.in.command.EditGameCommand;

public interface EditGameUseCase {
    void editGame(EditGameCommand command);
}
