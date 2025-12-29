package be.kdg.sillysealplatform.developer.port.in.usecase;

import be.kdg.sillysealplatform.developer.port.in.dto.command.EditGameCommand;

public interface EditGameUseCase {
    void editGame(EditGameCommand command);
}
