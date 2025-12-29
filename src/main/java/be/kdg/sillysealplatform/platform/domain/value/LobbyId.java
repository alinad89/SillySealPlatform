package be.kdg.sillysealplatform.platform.domain.value;

import java.util.UUID;

public record LobbyId(
        UUID id
) {
    public static LobbyId generate() {
        return new LobbyId(UUID.randomUUID());
    }

    public static LobbyId of(UUID id) {
        return new LobbyId(id);
    }
}
