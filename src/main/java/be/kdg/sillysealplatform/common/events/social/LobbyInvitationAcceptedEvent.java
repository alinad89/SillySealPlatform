package be.kdg.sillysealplatform.common.events.social;

import be.kdg.sillysealplatform.common.events.DomainEvent;

import java.time.LocalDateTime;
import java.util.UUID;

public record LobbyInvitationAcceptedEvent(
        UUID invitationId,
        UUID lobbyId,
        UUID senderId,
        UUID receiverId,
        LocalDateTime eventPit
) implements DomainEvent {

    public LobbyInvitationAcceptedEvent(UUID invitationId, UUID lobbyId, UUID senderId, UUID receiverId) {
        this(invitationId, lobbyId, senderId, receiverId, LocalDateTime.now());
    }
}
