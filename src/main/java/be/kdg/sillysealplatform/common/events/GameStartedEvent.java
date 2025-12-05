package be.kdg.sillysealplatform.common.events;

import be.kdg.sillysealplatform.common.events.DomainEvent;

import java.time.LocalDateTime;
import java.util.UUID;

public record GameStartedEvent(
        LocalDateTime eventPit,
        String sessionId,
        UUID lobbyId
) implements DomainEvent {

    public GameStartedEvent(String sessionId, UUID lobbyId) {
        this(LocalDateTime.now(), sessionId, lobbyId);
    }
}
