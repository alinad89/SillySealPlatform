package be.kdg.sillysealplatform.developer.ports.in;

import be.kdg.sillysealplatform.developer.ports.in.command.UpdateAchievementCommand;

public interface UpdateAchievementUseCase {
    void update(UpdateAchievementCommand command);
}
