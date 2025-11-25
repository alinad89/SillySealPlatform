package be.kdg.sillysealplatform.developer.ports.in;

import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.ports.in.command.CreateGameCommand;


public interface RegisterGameUseCase {
    Game createGame(CreateGameCommand command);
}
