package be.kdg.sillysealplatform.chessanticorruption.domain.value;

import java.util.Objects;
import java.util.UUID;

public record ExternalGameId(UUID value) {

    public ExternalGameId {
        Objects.requireNonNull(value, "value must not be null");
    }

    public static ExternalGameId fromString(String raw) {
        Objects.requireNonNull(raw, "raw must not be null");
        return new ExternalGameId(UUID.fromString(raw.trim()));
    }
}
