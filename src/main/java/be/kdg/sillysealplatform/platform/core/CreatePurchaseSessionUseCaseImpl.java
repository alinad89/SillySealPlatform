package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.port.in.CreatePurchaseSessionUseCase;
import be.kdg.sillysealplatform.platform.port.in.command.CreatePurchaseSessionCommand;
import be.kdg.sillysealplatform.platform.port.out.GamePaymentPort;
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
    private final GamePaymentPort gamePaymentPort;

    @Override
    public String handle(CreatePurchaseSessionCommand command) {
        var loadedPlayer = loadPlayerPort.loadPlayerBySub(command.sub());
        var loadedGame = loadGamePort.loadById(command.gameId());
        return gamePaymentPort.createPaymentLink(loadedGame,loadedPlayer);
    }
}
