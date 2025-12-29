package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.domain.GameHistory;
import be.kdg.sillysealplatform.platform.port.in.usecase.AddGameToGameLibraryUseCase;
import be.kdg.sillysealplatform.platform.port.out.SaveGameHistoryPort;
import be.kdg.sillysealplatform.platform.port.in.dto.command.AddGameToGameLibraryCommand;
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
public class AddGameToGameLibraryUseCaseImpl implements AddGameToGameLibraryUseCase {

    private final LoadGameLibraryPort loadGameLibraryPort;
    private final LoadGamePort loadGamePort;
    private final List<SaveGameLibraryPort> saveGameLibraryPorts;
    private final LoadPlayerPort loadPlayerPort;
    private final SaveGameHistoryPort saveGameHistoryPort;


    @Override
    public void handle(AddGameToGameLibraryCommand command) {
        var loadedPlayer = loadPlayerPort.loadPlayerBySub(command.externalReference());
        var loadedGameLibrary = loadGameLibraryPort.loadByOwner(loadedPlayer.getId());
        var loadedGame = loadGamePort.loadById(command.gameId());
        var gameHistoryStorage = GameHistory.create();
        saveGameHistoryPort.save(gameHistoryStorage);
        loadedGameLibrary.addGame(loadedGame, gameHistoryStorage, false);
        for (SaveGameLibraryPort saveGameLibraryPort : saveGameLibraryPorts) {
            saveGameLibraryPort.save(loadedGameLibrary);
        }
    }
}
