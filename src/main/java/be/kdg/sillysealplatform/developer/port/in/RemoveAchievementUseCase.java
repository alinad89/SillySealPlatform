package be.kdg.sillysealplatform.developer.port.in;

import be.kdg.sillysealplatform.developer.port.in.command.RemoveAchievementCommand;

public interface RemoveAchievementUseCase {
    void remove(RemoveAchievementCommand command);
}
