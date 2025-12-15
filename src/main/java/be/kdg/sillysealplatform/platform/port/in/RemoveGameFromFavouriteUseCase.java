package be.kdg.sillysealplatform.platform.port.in;

import be.kdg.sillysealplatform.platform.port.in.command.RemoveGameFromFavouriteCommand;

public interface RemoveGameFromFavouriteUseCase {
    void handle(RemoveGameFromFavouriteCommand command);
}
