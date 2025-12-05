package be.kdg.sillysealplatform.developer.ports.in.command;

import java.util.List;
import java.util.UUID;

public record RegisteredGameCommand(
        UUID registrationId,
        String name,
        String description,
        String rules,
        String version,
        List<String> tags,
        String frontendUrl,
        String thumbnailUrl,
        String coverImageUrl,
        List<AchievementData> availableAchievements
) {
    public record AchievementData(
            String name,
            String instructions,
            String urlIcon
    ) {}
}
