package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.domain.GameHistory;
import be.kdg.sillysealplatform.platform.port.in.usecase.ConfirmGamePurchaseUseCase;
import be.kdg.sillysealplatform.platform.port.in.dto.command.ConfirmGamePurchaseCommand;
import be.kdg.sillysealplatform.platform.port.out.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ConfirmGamePurchaseUseCaseImpl implements ConfirmGamePurchaseUseCase {

    private final LoadGameLibraryPort loadGameLibraryPort;
    private final LoadGamePort loadGamePort;
    private final List<SaveGameLibraryPort> saveGameLibraryPorts;
    private final SaveGameHistoryPort saveGameHistoryPorts;

    @Override
    public void handle(ConfirmGamePurchaseCommand command) {
        var loadedGameLibrary = loadGameLibraryPort.loadByOwner(command.playerId());
        var loadedGame = loadGamePort.loadById(command.gameId());
        var gameHistoryStorage = GameHistory.create();
        loadedGameLibrary.addGame(loadedGame, gameHistoryStorage, true);
        for (SaveGameLibraryPort saveGameLibraryPort : saveGameLibraryPorts){
            saveGameLibraryPort.save(loadedGameLibrary);
        }
    }
}
