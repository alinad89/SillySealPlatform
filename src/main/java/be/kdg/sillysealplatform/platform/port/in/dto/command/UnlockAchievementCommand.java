package be.kdg.sillysealplatform.platform.port.in.dto.command;

import be.kdg.sillysealplatform.platform.domain.value.AchievementId;
import be.kdg.sillysealplatform.platform.domain.value.GameId;

public record UnlockAchievementCommand(
        String achievementKey,
        String subjectId,
        GameId gameId
) {
}
