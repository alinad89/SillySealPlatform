package be.kdg.sillysealplatform.platform.domain.value;

import java.util.UUID;

public record LobbyMembershipId(
        UUID id
) {
    public static LobbyMembershipId random() {
        return new LobbyMembershipId(UUID.randomUUID());
    }
}
