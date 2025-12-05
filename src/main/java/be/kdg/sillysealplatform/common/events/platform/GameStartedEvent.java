package be.kdg.sillysealplatform.common.events.platform;

import be.kdg.sillysealplatform.common.events.DomainEvent;

import java.time.LocalDateTime;
import java.util.UUID;

public record GameStartedEvent(
        LocalDateTime eventPit,
        String sessionId,
        UUID lobbyId
) implements DomainEvent {
}
