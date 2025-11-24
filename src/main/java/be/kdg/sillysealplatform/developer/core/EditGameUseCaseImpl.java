package be.kdg.sillysealplatform.developer.core;

import be.kdg.sillysealplatform.developer.domain.Developer;
import be.kdg.sillysealplatform.developer.domain.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.GameId;
import be.kdg.sillysealplatform.developer.domain.exception.DeveloperNotFoundException;
import be.kdg.sillysealplatform.developer.domain.exception.GameNotFoundException;
import be.kdg.sillysealplatform.developer.domain.ports.in.EditGameUseCase;
import be.kdg.sillysealplatform.developer.domain.ports.in.command.EditGameCommand;
import be.kdg.sillysealplatform.developer.domain.ports.out.LoadDeveloperPort;
import be.kdg.sillysealplatform.developer.domain.ports.out.LoadGamePort;
import be.kdg.sillysealplatform.developer.domain.ports.out.SaveGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EditGameUseCaseImpl implements EditGameUseCase {

    private final LoadDeveloperPort loadDeveloperPort;
    private final SaveGamePort  saveGamePort;
    private final LoadGamePort loadGamePort;

    @Override
    public void editGame(EditGameCommand command) {
        DeveloperId developerId = command.developerId();

        // 1) Load aggregates
        Developer developer = loadDeveloperPort.findById(developerId)
                .orElseThrow(() -> new DeveloperNotFoundException(developerId));

        Game game = loadGamePort.load(command.gameId())
                .orElseThrow(() -> new GameNotFoundException(command.gameId()));

        // 2) Delegate business logic to domain
        Game editedGame = developer.editGame(
                game,
                command.description(),
                command.rules(),
                command.shortDescription(),
                command.tags(),
                command.version(),
                command.thumbnailUrl(),
                command.coverImageUrl(),
                command.backendBundleUrl(),
                command.frontendBundleUrl()
        );

        // 3) Persist
        saveGamePort.save(editedGame);
    }
}
