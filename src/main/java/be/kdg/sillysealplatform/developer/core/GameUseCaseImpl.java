package be.kdg.sillysealplatform.developer.core;

import be.kdg.sillysealplatform.developer.domain.Developer;
import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.commands.CreateGameCommand;
import be.kdg.sillysealplatform.developer.domain.ports.in.GameUseCase;
import be.kdg.sillysealplatform.developer.domain.ports.out.LoadDeveloperPort;
import be.kdg.sillysealplatform.developer.domain.ports.out.SaveGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class GameUseCaseImpl implements GameUseCase {

    private final SaveGamePort saveGamePort;
    private final LoadDeveloperPort loadDeveloperPort;

    @Override
    public Game createGame(CreateGameCommand command) {
        Developer developer = loadDeveloperPort.findById(command.developerId())
                .orElseThrow(() -> new IllegalArgumentException("Developer not found"));

        Game game = developer.createGame(
                command.key(),
                command.name(),
                command.description(),
                command.shortDescription(),
                command.rules(),
                command.version(),
                command.tags(),
                command.url(),
                command.thumbnailUrl(),
                command.coverImageUrl(),
                command.backendBundleUrl(),
                command.frontendBundleUrl()
        );

        return saveGamePort.save(game);
    }

}
