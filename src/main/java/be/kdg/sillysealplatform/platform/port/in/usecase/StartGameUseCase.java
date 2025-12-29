package be.kdg.sillysealplatform.platform.port.in.usecase;

import be.kdg.sillysealplatform.platform.port.in.dto.command.StartGameCommand;

public interface StartGameUseCase {
    void handle(StartGameCommand command);
}
