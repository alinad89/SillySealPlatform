package be.kdg.sillysealplatform.developer.ports.in.command;

import be.kdg.sillysealplatform.developer.domain.AchievementId;
import be.kdg.sillysealplatform.developer.domain.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.GameId;

public record UpdateAchievementCommand(
        GameId gameId,
        AchievementId achievementId,
        DeveloperId developerId,
        String name,
        String instructions,
        String iconUrl
) {
}
