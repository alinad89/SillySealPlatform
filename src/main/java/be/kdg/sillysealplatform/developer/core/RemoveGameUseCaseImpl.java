package be.kdg.sillysealplatform.developer.core;

import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.exception.GameNotFoundException;
import be.kdg.sillysealplatform.developer.ports.in.RemoveGameUseCase;
import be.kdg.sillysealplatform.developer.ports.in.command.RemoveGameCommand;
import be.kdg.sillysealplatform.developer.ports.out.DeleteGamePort;
import be.kdg.sillysealplatform.developer.ports.out.LoadGamePort;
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

        // Delete through all delete ports
        deleteGamePorts.forEach(port -> port.delete(game));
    }
}