package be.kdg.sillysealplatform.developer.core.usecase;

import be.kdg.sillysealplatform.developer.domain.game.Game;
import be.kdg.sillysealplatform.developer.domain.exception.DeveloperNotFoundException;
import be.kdg.sillysealplatform.developer.domain.exception.GameNotFoundException;
import be.kdg.sillysealplatform.developer.port.in.dto.command.MarkGameReadyForPublishingCommand;
import be.kdg.sillysealplatform.developer.port.in.usecase.MarkGameReadyForPublishingUseCase;
import be.kdg.sillysealplatform.developer.port.out.LoadDeveloperPort;
import be.kdg.sillysealplatform.developer.port.out.LoadGamePort;
import be.kdg.sillysealplatform.developer.port.out.SaveGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MarkGameReadyForPublishingUseCaseImpl implements MarkGameReadyForPublishingUseCase {

    private final LoadDeveloperPort loadDeveloperPort;
    private final LoadGamePort loadGamePort;
    private final List<SaveGamePort> saveGamePorts;

    @Override
    public void markGameReadyForPublishing(MarkGameReadyForPublishingCommand command) {

        // ensure developer exists
        var developer = loadDeveloperPort.findByExternalReference(command.developerReference())
                .orElseThrow(() -> new RuntimeException("Developer not found with external reference: " + command.developerReference().sub()));

        Game game = loadGamePort.load(command.gameId())
                .orElseThrow(() -> new GameNotFoundException(command.gameId()));

        // pass the acting developer id into the domain method
        game.markReadyForPublishing(developer.getId());

        saveGamePorts.forEach(port -> port.save(game));
    }
}
