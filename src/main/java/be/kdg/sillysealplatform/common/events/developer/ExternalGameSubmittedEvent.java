package be.kdg.sillysealplatform.common.events.developer;

import be.kdg.sillysealplatform.common.events.DomainEvent;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record ExternalGameSubmittedEvent(
        UUID registrationId,
        String name,
        String description,
        String rules,
        String version,
        List<String> tags,
        String frontendUrl,
        String thumbnailUrl,
        String coverImageUrl,
        List<AchievementPayload> availableAchievements,
        LocalDateTime eventPit
) implements DomainEvent {

    public record AchievementPayload(
            String code,
            String description,
            String iconUrl
    ) {
    }
}
