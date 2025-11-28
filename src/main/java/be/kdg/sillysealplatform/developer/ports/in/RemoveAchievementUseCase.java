package be.kdg.sillysealplatform.developer.ports.in;

import be.kdg.sillysealplatform.developer.ports.in.command.RemoveAchievementCommand;

public interface RemoveAchievementUseCase {
    void remove(RemoveAchievementCommand command);
}
