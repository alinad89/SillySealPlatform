package be.kdg.sillysealplatform.developer.port.in;

import be.kdg.sillysealplatform.developer.port.in.command.UpdateAchievementCommand;

public interface UpdateAchievementUseCase {
    void update(UpdateAchievementCommand command);
}
