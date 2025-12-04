package be.kdg.sillysealplatform.chessanticorruption.domain.messages;

import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalAchievementCode;
import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalGameId;
import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalPlayerName;

import java.util.Objects;
import java.util.UUID;

public record AchievementAcquiredMessage(
        ExternalGameId gameId,
        UUID playerId,
        ExternalPlayerName playerName,
        ExternalAchievementCode achievementType,
        String achievementDescription
) {

    public AchievementAcquiredMessage {
        Objects.requireNonNull(gameId, "gameId must not be null");
        Objects.requireNonNull(playerId, "playerId must not be null");
        Objects.requireNonNull(playerName, "playerName must not be null");
        Objects.requireNonNull(achievementType, "achievementType must not be null");
        if (achievementDescription == null || achievementDescription.isBlank()) {
            throw new IllegalArgumentException("achievementDescription must not be blank");
        }
    }
}
