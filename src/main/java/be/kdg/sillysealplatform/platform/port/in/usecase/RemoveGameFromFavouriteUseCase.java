package be.kdg.sillysealplatform.platform.port.in.usecase;

import be.kdg.sillysealplatform.platform.port.in.dto.command.RemoveGameFromFavouriteCommand;

public interface RemoveGameFromFavouriteUseCase {
    void handle(RemoveGameFromFavouriteCommand command);
}
