package be.kdg.sillysealplatform.platform.port.in;

import be.kdg.sillysealplatform.platform.port.in.command.AddGameToFavouriteCommand;

public interface AddGameToFavouriteUseCase {
    void handle(AddGameToFavouriteCommand command);
}