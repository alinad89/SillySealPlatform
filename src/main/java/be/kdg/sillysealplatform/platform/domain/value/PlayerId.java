package be.kdg.sillysealplatform.platform.domain.value;

import java.util.UUID;

public record PlayerId(
        UUID id
) {
    public static PlayerId generate() {
        return new PlayerId(UUID.randomUUID());
    }

    public static PlayerId of(UUID id) {
        return new PlayerId(id);
    }

}
