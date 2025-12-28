package be.kdg.sillysealplatform.platform.domain.value;

import java.util.UUID;

public record GameSessionId(
        UUID id
) {
    public static GameSessionId generate() {
        return new GameSessionId(UUID.randomUUID());
    }

    public static GameSessionId of(UUID id) {
        return new GameSessionId(id);
    }

}
