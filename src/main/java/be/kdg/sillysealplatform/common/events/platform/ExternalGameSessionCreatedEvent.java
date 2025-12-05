package be.kdg.sillysealplatform.common.events.platform;

import be.kdg.sillysealplatform.common.events.DomainEventWithCatalog;
import be.kdg.sillysealplatform.common.events.EventCatalog;

import java.time.LocalDateTime;
import java.util.UUID;

public record ExternalGameSessionCreatedEvent(
        LocalDateTime eventPit,
        EventCatalog eventCatalog,
        String playerIdpId1,
        String playerIdpId2,
        String gameUrl,
        UUID lobbyId
) implements DomainEventWithCatalog {
    public ExternalGameSessionCreatedEvent(LocalDateTime eventPit, EventCatalog eventCatalog, String playerIdpId1, String playerIdpId2, String gameUrl, UUID lobbyId) {
        this.eventPit = eventPit;
        this.eventCatalog = eventCatalog;
        this.playerIdpId1 = playerIdpId1;
        this.playerIdpId2 = playerIdpId2;
        this.gameUrl = gameUrl;
        this.lobbyId = lobbyId;
    }

    public ExternalGameSessionCreatedEvent(String playerIdpId1, String playerIdpId2, String gameUrl, UUID lobbyId) {
        this(LocalDateTime.now(), EventCatalog.GAMEFLOW_EXTERNAL_GAME_STARTED, playerIdpId1, playerIdpId2, gameUrl, lobbyId);
    }
}
