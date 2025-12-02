package be.kdg.sillysealplatform.platform.domain.value;

import java.util.UUID;

public record Achievement(
        AchievementId id,
        String name,
        String iconUrl,
        String instructions
) {
}
