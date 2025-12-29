package be.kdg.sillysealplatform.chessanticorruption.domain.value;

import java.util.Objects;
import java.util.UUID;

public record ExternalGameId(UUID value) {

    public ExternalGameId {
        Objects.requireNonNull(value, "value must not be null");
    }

    public static ExternalGameId generate() {
        return new ExternalGameId(UUID.randomUUID());
    }

    public static ExternalGameId of(UUID id) {
        return new ExternalGameId(id);
    }

    public static ExternalGameId fromString(String raw) {
        Objects.requireNonNull(raw, "raw must not be null");
        return new ExternalGameId(UUID.fromString(raw.trim()));
    }
}
