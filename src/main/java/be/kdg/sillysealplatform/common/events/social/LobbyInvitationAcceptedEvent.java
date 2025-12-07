package be.kdg.sillysealplatform.common.events.social;

import be.kdg.sillysealplatform.common.events.DomainEvent;

import java.time.LocalDateTime;
import java.util.UUID;

public record LobbyInvitationAcceptedEvent(
        UUID invitationId,
        UUID senderId,
        UUID receiverId,
        UUID lobbyId,
        LocalDateTime eventPit
) implements DomainEvent {

    public LobbyInvitationAcceptedEvent(
            UUID invitationId,
            UUID senderId,
            UUID receiverId,
            UUID lobbyId
    ) {
        this(
                invitationId,
                senderId,
                receiverId,
                lobbyId,
                LocalDateTime.now()
        );
    }
}
