package be.kdg.sillysealplatform.social.domain.ids;

import java.util.UUID;

public record PlayerId(UUID value) {
    public PlayerId {
        if (value == null) throw new IllegalArgumentException("PlayerId cannot be null");
    }

    public static PlayerId generate() {
        return new PlayerId(UUID.randomUUID());
    }

    public static PlayerId of(UUID id) {
        return new PlayerId(id);
    }
}
