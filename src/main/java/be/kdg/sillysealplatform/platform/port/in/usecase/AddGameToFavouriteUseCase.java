package be.kdg.sillysealplatform.platform.port.in.usecase;

import be.kdg.sillysealplatform.platform.port.in.dto.command.AddGameToFavouriteCommand;

public interface AddGameToFavouriteUseCase {
    void handle(AddGameToFavouriteCommand command);
}
