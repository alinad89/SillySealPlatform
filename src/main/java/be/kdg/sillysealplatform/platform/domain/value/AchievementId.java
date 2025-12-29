package be.kdg.sillysealplatform.platform.domain.value;

import java.util.UUID;

public record AchievementId(
        UUID id
) {
    public static AchievementId generate() {
        return new AchievementId(UUID.randomUUID());
    }

    public static AchievementId of(UUID id) {
        return new AchievementId(id);
    }
}
