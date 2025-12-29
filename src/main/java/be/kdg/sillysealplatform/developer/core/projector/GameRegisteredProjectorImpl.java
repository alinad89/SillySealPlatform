package be.kdg.sillysealplatform.developer.core.projector;

import be.kdg.sillysealplatform.developer.domain.*;
import be.kdg.sillysealplatform.developer.domain.game.Game;
import be.kdg.sillysealplatform.developer.domain.value.Achievement;
import be.kdg.sillysealplatform.developer.domain.game.GameFactory;
import be.kdg.sillysealplatform.developer.domain.game.GamePrice;
import be.kdg.sillysealplatform.developer.domain.value.id.ExternalUserReference;
import be.kdg.sillysealplatform.developer.port.in.projector.GameRegisteredProjector;
import be.kdg.sillysealplatform.developer.port.in.dto.command.RegisteredGameCommand;
import be.kdg.sillysealplatform.developer.port.out.SaveDeveloperPort;
import be.kdg.sillysealplatform.developer.port.out.SaveGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class GameRegisteredProjectorImpl implements GameRegisteredProjector {
    private final SaveDeveloperPort saveDeveloperPort;
    private final List<SaveGamePort> saveGamePorts;

    @Override
    public void project(RegisteredGameCommand command) {
        // create a dummy developer with the name from the game
        Developer developer = Developer.create(
                ExternalUserReference.of(command.registrationId().toString()),
                command.name(),
                command.name() + "email.com"
        );
        saveDeveloperPort.save(developer);
        // register a game -> call the factory method register with acvhievments
        List<GameTags> tagEnums = command.tags().stream()
                .map(GameTags::valueOf)
                .toList();

        List<Achievement> achievements = command.availableAchievements().stream()
                .map(a -> Achievement.create(
                        a.name(),
                        a.instructions(),
                        a.urlIcon()
                ))
                .toList();

        Game game = GameFactory.registerWithAchievements(
                command.name(),
                command.description(),
                // just reusing desc as short desc
                command.description(),
                command.rules(),
                command.version(),
                tagEnums,
                command.frontendUrl(),
                command.thumbnailUrl(),
                command.coverImageUrl(),
                null,
                developer.getId(),
                achievements,
                new GamePrice(BigDecimal.ZERO)
        );

        for (SaveGamePort port : saveGamePorts) {
            port.save(game);
        }
    }
}
