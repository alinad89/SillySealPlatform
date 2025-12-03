package be.kdg.sillysealplatform.common.events.platform;

import be.kdg.sillysealplatform.developer.domain.AchievementId;

import java.util.UUID;

public record AchievementEventPayload(
        UUID id,
        String name,
        String instructions,
        String iconUrl
) {
}
