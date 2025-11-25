package be.kdg.sillysealplatform.developer.ports.in;

import be.kdg.sillysealplatform.developer.ports.in.command.RemoveGameCommand;

public interface RemoveGameUseCase {
    void removeGame(RemoveGameCommand command);
}
