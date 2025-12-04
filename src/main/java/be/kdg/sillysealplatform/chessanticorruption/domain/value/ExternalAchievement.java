package be.kdg.sillysealplatform.chessanticorruption.domain.value;

import java.util.Objects;

public record ExternalAchievement(
        ExternalAchievementCode code,
        String description,
        String iconUrl
) {

    public ExternalAchievement {
        Objects.requireNonNull(code, "code must not be null");
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("description must not be blank");
        }
    }
}
