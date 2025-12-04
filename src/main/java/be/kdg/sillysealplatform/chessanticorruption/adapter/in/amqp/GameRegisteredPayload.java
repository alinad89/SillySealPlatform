package be.kdg.sillysealplatform.chessanticorruption.adapter.in.amqp;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record GameRegisteredPayload(
        @JsonProperty("registrationId") String registrationId,
        @JsonProperty("frontendUrl") String frontendUrl,
        @JsonProperty("pictureUrl") String pictureUrl,
        @JsonProperty("availableAchievements") List<AchievementPayload> availableAchievements,
        @JsonProperty("messageType") String messageType,
        @JsonProperty("timestamp") String timestamp
) {
    public record AchievementPayload(
            @JsonProperty("code") String code,
            @JsonProperty("description") String description
    ) {
    }
}
