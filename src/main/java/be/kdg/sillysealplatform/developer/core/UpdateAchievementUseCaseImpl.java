package be.kdg.sillysealplatform.developer.core;

import be.kdg.sillysealplatform.developer.domain.Achievement;
import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.exception.GameNotFoundException;
import be.kdg.sillysealplatform.developer.ports.in.UpdateAchievementUseCase;
import be.kdg.sillysealplatform.developer.ports.in.command.UpdateAchievementCommand;
import be.kdg.sillysealplatform.developer.ports.out.LoadGamePort;
import be.kdg.sillysealplatform.developer.ports.out.SaveGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UpdateAchievementUseCaseImpl implements UpdateAchievementUseCase {

    private final LoadGamePort loadGamePort;
    private final List<SaveGamePort> saveGamePorts;

    @Override
    public Achievement update(UpdateAchievementCommand command) {

        Game game = loadGamePort.load(command.gameId())
                .orElseThrow(() -> new GameNotFoundException(command.gameId()));

        Achievement updated = game.updateAchievement(
                command.developerId(),
                command.achievementId(),
                command.name(),
                command.instructions(),
                command.iconUrl()
        );

        saveGamePorts.forEach(port -> port.save(game));

        return updated;
    }
}
