package be.kdg.sillysealplatform.developer.core;

import be.kdg.sillysealplatform.developer.domain.Achievement;
import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.exception.GameNotFoundException;
import be.kdg.sillysealplatform.developer.port.in.UpdateAchievementUseCase;
import be.kdg.sillysealplatform.developer.port.in.command.UpdateAchievementCommand;
import be.kdg.sillysealplatform.developer.port.out.LoadGamePort;
import be.kdg.sillysealplatform.developer.port.out.SaveGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UpdateAchievementUseCaseImpl implements UpdateAchievementUseCase {

    private final LoadGamePort loadGamePort;
    private final List<SaveGamePort> saveGamePorts;

    @Override
    public void update(UpdateAchievementCommand command) {
        Game game = loadGamePort.load(command.gameId())
                .orElseThrow(() -> new GameNotFoundException(command.gameId()));

        game.updateAchievement(
                command.developerId(),
                command.achievementId(),
                command.name(),
                command.instructions(),
                command.iconUrl()
        );

        saveGamePorts.forEach(port -> port.save(game));
    }

}
