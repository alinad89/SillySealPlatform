package be.kdg.sillysealplatform.common.events.platform;

import java.util.List;
import java.util.UUID;

public record GamePublishedEvent(
        UUID id,
        String name,
        String description,
        String thumbnail,
        String coverImageUrl,
        String rules,
        String shortDescription,
        List<String> tags,
        String version,
        List<AchievementEventPayload> achievements,
        String url,
        boolean external,
        String developerName
) {
}
