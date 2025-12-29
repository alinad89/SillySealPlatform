package be.kdg.sillysealplatform.developer.port.in.usecase;

import be.kdg.sillysealplatform.developer.port.in.dto.command.UpdateAchievementCommand;

public interface UpdateAchievementUseCase {
    void update(UpdateAchievementCommand command);
}
