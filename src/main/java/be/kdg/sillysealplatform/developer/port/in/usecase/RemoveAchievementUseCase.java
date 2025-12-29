package be.kdg.sillysealplatform.developer.port.in.usecase;

import be.kdg.sillysealplatform.developer.port.in.dto.command.RemoveAchievementCommand;

public interface RemoveAchievementUseCase {
    void remove(RemoveAchievementCommand command);
}
