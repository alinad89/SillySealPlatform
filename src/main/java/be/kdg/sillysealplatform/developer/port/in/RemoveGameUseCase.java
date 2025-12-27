package be.kdg.sillysealplatform.developer.port.in;

import be.kdg.sillysealplatform.developer.port.in.command.RemoveGameCommand;

public interface RemoveGameUseCase {
    void removeGame(RemoveGameCommand command);
}
