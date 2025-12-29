package be.kdg.sillysealplatform.developer.core.usecase;

import be.kdg.sillysealplatform.developer.domain.game.GameFactory;
import be.kdg.sillysealplatform.developer.domain.exception.DeveloperNotFoundException;
import be.kdg.sillysealplatform.developer.domain.game.Game;
import be.kdg.sillysealplatform.developer.port.in.dto.command.CreateGameCommand;
import be.kdg.sillysealplatform.developer.port.in.usecase.RegisterGameUseCase;
import be.kdg.sillysealplatform.developer.port.out.LoadDeveloperPort;
import be.kdg.sillysealplatform.developer.port.out.SaveDeveloperPort;
import be.kdg.sillysealplatform.developer.port.out.SaveGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class RegisterGameUseCaseImpl implements RegisterGameUseCase {

    private final List<SaveGamePort> saveGamePorts;
    private final LoadDeveloperPort loadDeveloperPort;
    private final List<SaveDeveloperPort> saveDeveloperPorts;

    @Override
    public Game createGame(CreateGameCommand command) {
        var loadedDeveloper = loadDeveloperPort.findByExternalReference(command.developerReference())
                .orElseThrow(() -> new RuntimeException("Developer not found with external reference: " + command.developerReference().sub()));


        Game game = GameFactory.register(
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
                loadedDeveloper.getId(),
                command.price(),
                loadedDeveloper.getCurrentApiKey()
        );
        for (SaveGamePort port : saveGamePorts) {
            game = port.save(game);
        }
        loadedDeveloper.regenerateApiKey();
        saveDeveloperPorts.forEach(p -> p.save(loadedDeveloper));
        return game;
    }

}
