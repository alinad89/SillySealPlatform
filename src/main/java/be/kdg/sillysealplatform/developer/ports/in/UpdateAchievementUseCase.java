package be.kdg.sillysealplatform.developer.ports.in;

import be.kdg.sillysealplatform.developer.domain.Achievement;
import be.kdg.sillysealplatform.developer.ports.in.command.UpdateAchievementCommand;

public interface UpdateAchievementUseCase {
    Achievement update(UpdateAchievementCommand command);
}
