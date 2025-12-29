package be.kdg.sillysealplatform.developer.domain.value.id;

import java.util.UUID;

public record GameId(
        UUID id
) {
    public static GameId generate() {
        return new GameId(UUID.randomUUID());
    }

    public static GameId of(UUID id) {
        return new GameId(id);
    }
}
