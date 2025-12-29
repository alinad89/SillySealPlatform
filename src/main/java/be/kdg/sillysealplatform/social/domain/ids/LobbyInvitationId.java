package be.kdg.sillysealplatform.social.domain.ids;

import java.util.UUID;

public record LobbyInvitationId(UUID value) {
    public LobbyInvitationId {
        if (value == null) throw new IllegalArgumentException("LobbyInvitationId cannot be null");
    }

    public static LobbyInvitationId generate() {
        return new LobbyInvitationId(UUID.randomUUID());
    }

    public static LobbyInvitationId of(UUID id) {
        return new LobbyInvitationId(id);
    }

}
