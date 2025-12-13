package be.kdg.sillysealplatform.platform.adapter.in.response;

import be.kdg.sillysealplatform.platform.domain.value.Achievement;

public record PlatformGameAchievementResponse(
        String id,
        String name,
        String iconUrl,
        String instructions
) {
    public static PlatformGameAchievementResponse fromDomain(Achievement achievement) {
        return new PlatformGameAchievementResponse(
                achievement.id().id().toString(),
                achievement.name(),
                achievement.iconUrl(),
                achievement.instructions()
        );
    }
}
