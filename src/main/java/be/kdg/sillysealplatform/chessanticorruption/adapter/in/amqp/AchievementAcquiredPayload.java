package be.kdg.sillysealplatform.chessanticorruption.adapter.in.amqp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record AchievementAcquiredPayload(
        @JsonProperty("gameId") String gameId,
        @JsonProperty("game_id") String gameIdSnakeCase,
        @JsonProperty("playerId") String playerId,
        @JsonProperty("player_id") String playerIdSnakeCase,
        @JsonProperty("playerName") String playerName,
        @JsonProperty("player_name") String playerNameSnakeCase,
        @JsonProperty("achievementType") String achievementType,
        @JsonProperty("achievement_type") String achievementTypeSnakeCase,
        @JsonProperty("achievementDescription") String achievementDescription,
        @JsonProperty("achievement_description") String achievementDescriptionSnakeCase,
        @JsonProperty("messageType") String messageType,
        @JsonProperty("message_type") String messageTypeSnakeCase,
        @JsonProperty("timestamp") String timestamp
) {
    public String resolvedGameId() {
        return gameId != null && !gameId.isBlank() ? gameId : gameIdSnakeCase;
    }

    public String resolvedPlayerId() {
        return playerId != null && !playerId.isBlank() ? playerId : playerIdSnakeCase;
    }

    public String resolvedAchievementType() {
        return achievementType != null && !achievementType.isBlank() ? achievementType : achievementTypeSnakeCase;
    }
}
