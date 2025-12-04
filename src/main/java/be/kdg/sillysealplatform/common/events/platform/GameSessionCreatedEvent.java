package be.kdg.sillysealplatform.common.events.platform;

import be.kdg.sillysealplatform.common.events.DomainEventWithCatalog;
import be.kdg.sillysealplatform.common.events.EventCatalog;

import java.time.LocalDateTime;
import java.util.UUID;

public record GameSessionCreatedEvent(LocalDateTime eventPit,
                                      EventCatalog eventCatalog,
                                      String sessionLink,
                                      UUID lobbyId) implements DomainEventWithCatalog {
    public GameSessionCreatedEvent(String sessionLink, UUID lobbyId) {
        this(LocalDateTime.now(),EventCatalog.GAMEFLOW_GAME_STARTED, sessionLink, lobbyId);
    }

    public GameSessionCreatedEvent(LocalDateTime eventPit, EventCatalog eventCatalog, String sessionLink, UUID lobbyId) {
        this.eventPit = eventPit;
        this.eventCatalog = eventCatalog;
        this.sessionLink = sessionLink;
        this.lobbyId = lobbyId;
    }
}
