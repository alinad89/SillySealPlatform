package be.kdg.sillysealplatform.developer.ports.in;

import be.kdg.sillysealplatform.developer.domain.Achievement;
import be.kdg.sillysealplatform.developer.ports.in.command.CreateAchievementCommand;

public interface CreateAchievementUseCase {
    Achievement createAchievement(CreateAchievementCommand command);
}
