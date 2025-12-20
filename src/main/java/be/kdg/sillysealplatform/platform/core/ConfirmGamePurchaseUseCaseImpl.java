package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.domain.GameHistory;
import be.kdg.sillysealplatform.platform.port.in.ConfirmGamePurchaseUseCase;
import be.kdg.sillysealplatform.platform.port.in.command.ConfirmGamePurchaseCommand;
import be.kdg.sillysealplatform.platform.port.out.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class ConfirmGamePurchaseUseCaseImpl implements ConfirmGamePurchaseUseCase {

    private final LoadGameLibraryPort loadGameLibraryPort;
    private final LoadGamePort loadGamePort;
    private final SaveGameLibraryPort saveGameLibraryPort;
    private final SaveGameHistoryPort saveGameHistoryPort;

    @Override
    public void handle(ConfirmGamePurchaseCommand command) {
        var loadedGameLibrary = loadGameLibraryPort.loadByOwner(command.playerId());
        var loadedGame = loadGamePort.loadById(command.gameId());
        var gameHistoryStorage = GameHistory.create();
        saveGameHistoryPort.save(gameHistoryStorage);
        loadedGameLibrary.addGame(loadedGame, gameHistoryStorage, true);
        saveGameLibraryPort.save(loadedGameLibrary);
    }
}
