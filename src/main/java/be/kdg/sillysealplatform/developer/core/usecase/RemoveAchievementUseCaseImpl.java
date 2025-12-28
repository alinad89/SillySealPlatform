package be.kdg.sillysealplatform.developer.core.usecase;


import be.kdg.sillysealplatform.developer.domain.game.Game;
import be.kdg.sillysealplatform.developer.domain.exception.GameNotFoundException;
import be.kdg.sillysealplatform.developer.port.in.dto.command.RemoveAchievementCommand;
import be.kdg.sillysealplatform.developer.port.in.usecase.RemoveAchievementUseCase;
import be.kdg.sillysealplatform.developer.port.out.LoadGamePort;
import be.kdg.sillysealplatform.developer.port.out.SaveGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RemoveAchievementUseCaseImpl implements RemoveAchievementUseCase {

    private final LoadGamePort loadGamePort;
    private final List<SaveGamePort> saveGamePorts;

    @Override
    public void remove(RemoveAchievementCommand command) {

        Game game = loadGamePort.load(command.gameId())
                .orElseThrow(() -> new GameNotFoundException(command.gameId()));

        game.removeAchievement(
                command.developerId(),
                command.achievementId()
        );

        saveGamePorts.forEach(port -> port.save(game));
    }
}
