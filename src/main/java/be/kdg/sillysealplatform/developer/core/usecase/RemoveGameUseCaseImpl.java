package be.kdg.sillysealplatform.developer.core.usecase;

import be.kdg.sillysealplatform.developer.domain.game.Game;
import be.kdg.sillysealplatform.developer.domain.exception.GameNotFoundException;
import be.kdg.sillysealplatform.developer.port.in.dto.command.RemoveGameCommand;
import be.kdg.sillysealplatform.developer.port.in.usecase.RemoveGameUseCase;
import be.kdg.sillysealplatform.developer.port.out.DeleteGamePort;
import be.kdg.sillysealplatform.developer.port.out.LoadGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class RemoveGameUseCaseImpl implements RemoveGameUseCase {

    private final LoadGamePort loadGamePort;
    private final List<DeleteGamePort> deleteGamePorts;

    @Override
    public void removeGame(RemoveGameCommand command) {
        Game game = loadGamePort.load(command.gameId())
                .orElseThrow(() -> new GameNotFoundException(command.gameId()));

        game.remove(command.developerId());

        deleteGamePorts.forEach(port -> port.delete(game));
    }
}
