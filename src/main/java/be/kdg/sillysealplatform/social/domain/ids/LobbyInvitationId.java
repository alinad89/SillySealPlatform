package be.kdg.sillysealplatform.social.domain.ids;

import java.util.UUID;

public record LobbyInvitationId(UUID value) {
    public LobbyInvitationId {
        if (value == null) throw new IllegalArgumentException("LobbyInvitationId cannot be null");
    }

    public static LobbyInvitationId random() {
        return new LobbyInvitationId(UUID.randomUUID());
    }
}
