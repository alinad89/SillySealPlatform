package be.kdg.sillysealplatform.developer.domain.ports.in;

import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.ports.in.command.CreateGameCommand;


public interface RegisterGameUseCase {
    Game createGame(CreateGameCommand command);
}
