package be.kdg.sillysealplatform.platform.port.in;

import be.kdg.sillysealplatform.platform.port.in.command.UnlockAchievementCommand;

public interface AchievementUnlockedProjector {
    void project(UnlockAchievementCommand command);
}
