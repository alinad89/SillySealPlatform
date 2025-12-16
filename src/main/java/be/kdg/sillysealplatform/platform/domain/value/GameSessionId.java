package be.kdg.sillysealplatform.platform.domain.value;

import java.util.UUID;

public record GameSessionId(
        UUID id
) {
    public static GameSessionId random() {
        return new GameSessionId(UUID.randomUUID());
    }
}
