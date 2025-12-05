package be.kdg.sillysealplatform.chessanticorruption.domain.value;

import java.util.Locale;
import java.util.Objects;

public record ExternalAchievementCode(String value) {

    public ExternalAchievementCode {
        String sanitized = value.trim();
        if (sanitized.isEmpty()) {
            throw new IllegalArgumentException("achievement code must not be blank");
        }
        value = sanitized.toUpperCase(Locale.ROOT);
    }
    public static ExternalAchievementCode of(String raw) {
        return new ExternalAchievementCode(raw);
    }
}
