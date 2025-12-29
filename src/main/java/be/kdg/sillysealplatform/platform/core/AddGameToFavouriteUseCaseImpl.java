package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.port.in.usecase.AddGameToFavouriteUseCase;
import be.kdg.sillysealplatform.platform.port.in.dto.command.AddGameToFavouriteCommand;
import be.kdg.sillysealplatform.platform.port.out.LoadGameLibraryPort;
import be.kdg.sillysealplatform.platform.port.out.LoadGamePort;
import be.kdg.sillysealplatform.platform.port.out.LoadPlayerPort;
import be.kdg.sillysealplatform.platform.port.out.SaveGameLibraryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AddGameToFavouriteUseCaseImpl implements AddGameToFavouriteUseCase {

    private final LoadPlayerPort loadPlayerPort;
    private final LoadGameLibraryPort loadGameLibraryPort;
    private final List<SaveGameLibraryPort> saveGameLibraryPorts;

    @Override
    public void handle(AddGameToFavouriteCommand command) {
        var loadedPlayer = loadPlayerPort.loadPlayerBySub(command.externalReference());
        var loadedGameLibrary = loadGameLibraryPort.loadByOwner(loadedPlayer.getId());
        loadedGameLibrary.addGameToFavourites(command.gameId());
        for (SaveGameLibraryPort saveGameLibraryPort : saveGameLibraryPorts){
            saveGameLibraryPort.save(loadedGameLibrary);
        }
    }
}
