package be.kdg.sillysealplatform.developer.port.in.dto.command;

import be.kdg.sillysealplatform.developer.domain.value.id.AchievementId;
import be.kdg.sillysealplatform.developer.domain.value.id.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.value.id.GameId;

public record RemoveAchievementCommand(
        GameId gameId,
        AchievementId achievementId,
        DeveloperId developerId
) {
}
