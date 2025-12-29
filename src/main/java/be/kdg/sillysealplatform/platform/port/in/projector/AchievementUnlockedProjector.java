package be.kdg.sillysealplatform.platform.port.in.projector;

import be.kdg.sillysealplatform.platform.port.in.dto.command.UnlockAchievementCommand;

public interface AchievementUnlockedProjector {
    void project(UnlockAchievementCommand command);
}
