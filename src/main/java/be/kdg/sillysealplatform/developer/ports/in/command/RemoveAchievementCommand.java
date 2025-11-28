package be.kdg.sillysealplatform.developer.ports.in.command;

import be.kdg.sillysealplatform.developer.domain.AchievementId;
import be.kdg.sillysealplatform.developer.domain.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.GameId;

public record RemoveAchievementCommand(
        GameId gameId,
        AchievementId achievementId,
        DeveloperId developerId
) {
}
