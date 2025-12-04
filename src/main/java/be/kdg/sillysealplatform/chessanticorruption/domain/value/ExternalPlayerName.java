package be.kdg.sillysealplatform.chessanticorruption.domain.value;

import java.util.Objects;

public record ExternalPlayerName(String value) {

    public ExternalPlayerName {
        Objects.requireNonNull(value, "value must not be null");
        var sanitized = value.trim();
        if (sanitized.isEmpty()) {
            throw new IllegalArgumentException("player name must not be blank");
        }
        value = sanitized;
    }

    public static ExternalPlayerName of(String raw) {
        return new ExternalPlayerName(raw);
    }
}
