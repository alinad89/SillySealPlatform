package be.kdg.sillysealplatform.developer.core;

import be.kdg.sillysealplatform.developer.domain.exception.DeveloperNotFoundException;
import be.kdg.sillysealplatform.developer.domain.Developer;
import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.ports.in.command.CreateGameCommand;
import be.kdg.sillysealplatform.developer.domain.ports.in.RegisterGameUseCase;
import be.kdg.sillysealplatform.developer.domain.ports.out.LoadDeveloperPort;
import be.kdg.sillysealplatform.developer.domain.ports.out.SaveGamePort;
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

    @Override
    public Game createGame(CreateGameCommand command) {
        loadDeveloperPort.findById(command.developerId())
                .orElseThrow(() -> new DeveloperNotFoundException(command.developerId()));


        Game game = Game.create(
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
                command.developerId() // important: ownership
        );
        for (SaveGamePort port : saveGamePorts) {
            game = port.save(game);
        }

        return game;
    }

}
