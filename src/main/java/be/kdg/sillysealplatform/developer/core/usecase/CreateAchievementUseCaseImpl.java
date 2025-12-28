package be.kdg.sillysealplatform.developer.core.usecase;

import be.kdg.sillysealplatform.developer.domain.value.Achievement;
import be.kdg.sillysealplatform.developer.domain.game.Game;
import be.kdg.sillysealplatform.developer.domain.exception.GameNotFoundException;
import be.kdg.sillysealplatform.developer.port.in.dto.command.CreateAchievementCommand;
import be.kdg.sillysealplatform.developer.port.in.usecase.CreateAchievementUseCase;
import be.kdg.sillysealplatform.developer.port.out.LoadGamePort;
import be.kdg.sillysealplatform.developer.port.out.SaveGamePort;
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
