package be.kdg.sillysealplatform.common.events.platform;

import be.kdg.sillysealplatform.common.events.DomainEventWithCatalog;
import be.kdg.sillysealplatform.common.events.EventCatalog;

import java.time.LocalDateTime;
import java.util.UUID;

public record GameSessionFinishedEvent(LocalDateTime eventPit,
                                       EventCatalog eventCatalog,
                                       UUID lobbyId) implements DomainEventWithCatalog {
    public GameSessionFinishedEvent(String sessionLink, UUID lobbyId) {
        this(LocalDateTime.now(),EventCatalog.GAMEFLOW_GAME_FINISHED, lobbyId);
    }

    public GameSessionFinishedEvent(LocalDateTime eventPit, EventCatalog eventCatalog, UUID lobbyId) {
        this.eventPit = eventPit;
        this.eventCatalog = eventCatalog;
        this.lobbyId = lobbyId;
    }
}
