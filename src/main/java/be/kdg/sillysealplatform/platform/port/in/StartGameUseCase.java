package be.kdg.sillysealplatform.platform.port.in;

import be.kdg.sillysealplatform.platform.port.in.command.StartGameCommand;

public interface StartGameUseCase {
    void handle(StartGameCommand command);
}
