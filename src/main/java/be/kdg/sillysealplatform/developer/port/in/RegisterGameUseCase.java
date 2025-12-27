package be.kdg.sillysealplatform.developer.port.in;

import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.port.in.command.CreateGameCommand;


public interface RegisterGameUseCase {
    Game createGame(CreateGameCommand command);
}
