package be.kdg.sillysealplatform.platform.domain.value;

import java.util.UUID;

public record LobbyMembershipId(
        UUID id
) {
    public static LobbyMembershipId generate() {
        return new LobbyMembershipId(UUID.randomUUID());
    }

    public static LobbyMembershipId of(UUID id) {
        return new LobbyMembershipId(id);
    }

}
