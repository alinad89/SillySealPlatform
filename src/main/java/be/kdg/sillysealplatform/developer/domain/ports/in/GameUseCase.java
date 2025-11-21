package be.kdg.sillysealplatform.developer.domain.ports.in;

import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.commands.CreateGameCommand;


public interface GameUseCase {
    Game createGame(CreateGameCommand command);
}
