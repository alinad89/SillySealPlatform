package be.kdg.sillysealplatform.developer.port.in.usecase;

import be.kdg.sillysealplatform.developer.domain.game.Game;
import be.kdg.sillysealplatform.developer.port.in.dto.command.CreateGameCommand;


public interface RegisterGameUseCase {
    Game createGame(CreateGameCommand command);
}
