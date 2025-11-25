package be.kdg.sillysealplatform.developer.core;

import be.kdg.sillysealplatform.developer.domain.Developer;
import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.exception.DeveloperNotFoundException;
import be.kdg.sillysealplatform.developer.domain.exception.GameNotFoundException;
import be.kdg.sillysealplatform.developer.domain.ports.in.MarkGameReadyForPublishingUseCase;
import be.kdg.sillysealplatform.developer.domain.ports.in.command.MarkGameReadyForPublishingCommand;
import be.kdg.sillysealplatform.developer.domain.ports.out.LoadDeveloperPort;
import be.kdg.sillysealplatform.developer.domain.ports.out.LoadGamePort;
import be.kdg.sillysealplatform.developer.domain.ports.out.SaveDeveloperPort;
import be.kdg.sillysealplatform.developer.domain.ports.out.SaveGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MarkGameReadyForPublishingUseCaseImpl implements MarkGameReadyForPublishingUseCase {

    private final LoadDeveloperPort loadDeveloperPort;
    private final SaveDeveloperPort saveDeveloperPort;
    private final LoadGamePort loadGamePort;
    private final SaveGamePort saveGamePort;

    @Override
    public void markGameReadyForPublishing(MarkGameReadyForPublishingCommand command) {

        Developer developer = loadDeveloperPort.findById(command.developerId())
                .orElseThrow(() -> new DeveloperNotFoundException(command.developerId()));

        Game game = loadGamePort.load(command.gameId())
                .orElseThrow(() -> new GameNotFoundException(command.gameId()));

        Game updated = developer.markGameReadyForPublishing(game);

        saveDeveloperPort.save(developer);
        saveGamePort.save(updated);
    }
}
