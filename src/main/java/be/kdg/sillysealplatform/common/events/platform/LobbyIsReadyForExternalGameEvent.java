package be.kdg.sillysealplatform.common.events.platform;

import be.kdg.sillysealplatform.common.events.DomainEventWithCatalog;
import be.kdg.sillysealplatform.common.events.EventCatalog;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record LobbyIsReadyForExternalGameEvent(
        LocalDateTime eventPit,
        EventCatalog eventCatalog,
        UUID lobbyId,
        List<UUID> players
) implements DomainEventWithCatalog {
    public LobbyIsReadyForExternalGameEvent(LocalDateTime eventPit, EventCatalog eventCatalog, UUID lobbyId, List<UUID> players) {
        this.eventPit = eventPit;
        this.eventCatalog = eventCatalog;
        this.lobbyId = lobbyId;
        this.players = players;
    }

    public LobbyIsReadyForExternalGameEvent(UUID lobbyId, List<UUID> players) {
        this(LocalDateTime.now(), EventCatalog.LOBBY_IS_READY_TO_START_EXTERNAL_GAME, lobbyId, players);
    }
}
