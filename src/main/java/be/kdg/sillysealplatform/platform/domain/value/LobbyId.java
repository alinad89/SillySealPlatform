package be.kdg.sillysealplatform.platform.domain.value;

import java.util.UUID;

public record LobbyId(
        UUID id
) {
    public static LobbyId random() {
        return new LobbyId(UUID.randomUUID());
    }
}
