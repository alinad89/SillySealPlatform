package be.kdg.sillysealplatform.developer.port.in.usecase;

import be.kdg.sillysealplatform.developer.port.in.dto.command.RemoveGameCommand;

public interface RemoveGameUseCase {
    void removeGame(RemoveGameCommand command);
}
