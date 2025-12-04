package be.kdg.sillysealplatform.chessanticorruption.domain.messages;

import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalAchievement;

import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public record GameRegisteredMessage(
        UUID registrationId,
        String frontendUrl,
        String pictureUrl,
        List<ExternalAchievement> availableAchievements,
        Instant occurredAt
) {

    public GameRegisteredMessage {
        Objects.requireNonNull(registrationId, "registrationId must not be null");
        requireNonBlank(frontendUrl, "frontendUrl");
        requireNonBlank(pictureUrl, "pictureUrl");
        availableAchievements = List.copyOf(Objects.requireNonNull(availableAchievements, "availableAchievements must not be null"));
        occurredAt = Objects.requireNonNullElseGet(occurredAt, Instant::now);
    }

    private static void requireNonBlank(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " must not be blank");
        }
    }
}
