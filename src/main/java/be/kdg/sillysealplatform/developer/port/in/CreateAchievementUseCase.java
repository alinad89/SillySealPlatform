package be.kdg.sillysealplatform.developer.port.in;

import be.kdg.sillysealplatform.developer.domain.value.Achievement;
import be.kdg.sillysealplatform.developer.port.in.command.CreateAchievementCommand;

public interface CreateAchievementUseCase {
    Achievement createAchievement(CreateAchievementCommand command);
}
