package be.kdg.sillysealplatform.developer.core.usecase;

import be.kdg.sillysealplatform.developer.domain.game.Game;
import be.kdg.sillysealplatform.developer.domain.exception.GameNotFoundException;
import be.kdg.sillysealplatform.developer.port.in.dto.command.RemoveGameCommand;
import be.kdg.sillysealplatform.developer.port.in.usecase.RemoveGameUseCase;
import be.kdg.sillysealplatform.developer.port.out.DeleteGamePort;
import be.kdg.sillysealplatform.developer.port.out.LoadDeveloperPort;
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
    private final LoadDeveloperPort loadDeveloperPort;
    private final List<DeleteGamePort> deleteGamePorts;

    @Override
    public void removeGame(RemoveGameCommand command) {
        var developer = loadDeveloperPort.findByExternalReference(command.developerReference())
                .orElseThrow(() -> new RuntimeException("Developer not found with external reference: " + command.developerReference().sub()));

        Game game = loadGamePort.load(command.gameId())
                .orElseThrow(() -> new GameNotFoundException(command.gameId()));

        game.remove(developer.getId());

        deleteGamePorts.forEach(port -> port.delete(game));
    }
}
