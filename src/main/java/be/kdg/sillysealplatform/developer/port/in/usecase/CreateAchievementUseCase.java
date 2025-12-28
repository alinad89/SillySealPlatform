package be.kdg.sillysealplatform.developer.port.in.usecase;

import be.kdg.sillysealplatform.developer.domain.value.Achievement;
import be.kdg.sillysealplatform.developer.port.in.dto.command.CreateAchievementCommand;

public interface CreateAchievementUseCase {
    Achievement createAchievement(CreateAchievementCommand command);
}
