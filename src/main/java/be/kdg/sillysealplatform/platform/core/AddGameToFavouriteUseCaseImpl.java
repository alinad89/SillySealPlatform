package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.port.in.AddGameToFavouriteUseCase;
import be.kdg.sillysealplatform.platform.port.in.command.AddGameToFavouriteCommand;
import be.kdg.sillysealplatform.platform.port.out.LoadGameLibraryPort;
import be.kdg.sillysealplatform.platform.port.out.LoadGamePort;
import be.kdg.sillysealplatform.platform.port.out.LoadPlayerPort;
import be.kdg.sillysealplatform.platform.port.out.SaveGameLibraryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class AddGameToFavouriteUseCaseImpl implements AddGameToFavouriteUseCase {

    private final LoadPlayerPort loadPlayerPort;
    private final LoadGameLibraryPort loadGameLibraryPort;
    private final SaveGameLibraryPort saveGameLibraryPort;

    @Override
    public void handle(AddGameToFavouriteCommand command) {
        var loadedPlayer = loadPlayerPort.loadPlayerBySub(command.externalReference());
        var loadedGameLibrary = loadGameLibraryPort.loadByOwner(loadedPlayer.getId());
        loadedGameLibrary.addGameToFavourites(command.gameId());
        saveGameLibraryPort.save(loadedGameLibrary);
    }
}
