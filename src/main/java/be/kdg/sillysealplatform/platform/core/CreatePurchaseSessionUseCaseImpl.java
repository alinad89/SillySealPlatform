package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.domain.exceptions.GameAlreadyInGameLibraryException;
import be.kdg.sillysealplatform.platform.port.in.usecase.CreatePurchaseSessionUseCase;
import be.kdg.sillysealplatform.platform.port.in.dto.command.CreatePurchaseSessionCommand;
import be.kdg.sillysealplatform.platform.port.out.GamePaymentPort;
import be.kdg.sillysealplatform.platform.port.out.LoadGameLibraryPort;
import be.kdg.sillysealplatform.platform.port.out.LoadGamePort;
import be.kdg.sillysealplatform.platform.port.out.LoadPlayerPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class CreatePurchaseSessionUseCaseImpl implements CreatePurchaseSessionUseCase {
    private final LoadPlayerPort loadPlayerPort;
    private final LoadGamePort loadGamePort;
    private final LoadGameLibraryPort loadGameLibraryPort;
    private final GamePaymentPort gamePaymentPort;

    @Override
    public String handle(CreatePurchaseSessionCommand command) {
        var loadedPlayer = loadPlayerPort.loadPlayerBySub(command.sub());
        var loadedGame = loadGamePort.loadById(command.gameId());
        var loadedLibrary = loadGameLibraryPort.loadByOwner(loadedPlayer.getId());
        if (loadedLibrary.isGameAcquired(loadedGame.id())) {
            throw new GameAlreadyInGameLibraryException("Game is already in the game library");
        }
        return gamePaymentPort.createPaymentLink(loadedGame,loadedPlayer);
    }
}
