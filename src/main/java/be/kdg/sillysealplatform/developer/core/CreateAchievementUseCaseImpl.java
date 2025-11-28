package be.kdg.sillysealplatform.developer.core;

import be.kdg.sillysealplatform.developer.domain.Achievement;
import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.exception.GameNotFoundException;
import be.kdg.sillysealplatform.developer.ports.in.CreateAchievementUseCase;
import be.kdg.sillysealplatform.developer.ports.in.command.CreateAchievementCommand;
import be.kdg.sillysealplatform.developer.ports.out.LoadGamePort;
import be.kdg.sillysealplatform.developer.ports.out.SaveGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CreateAchievementUseCaseImpl implements CreateAchievementUseCase {

    private final LoadGamePort loadGamePort;
    private final List<SaveGamePort> saveGamePorts;

    @Override
    public Achievement createAchievement(CreateAchievementCommand command) {

        Game game = loadGamePort.load(command.gameId())
                .orElseThrow(() -> new GameNotFoundException(command.gameId()));

        Achievement achievement = game.addAchievement(
                command.developerId(),
                command.name(),
                command.instructions(),
                command.iconUrl()
        );

        saveGamePorts.forEach(port -> port.save(game));

        return achievement;
    }
}
