package be.kdg.sillysealplatform.common.events.platform;

import be.kdg.sillysealplatform.common.events.DomainEvent;
import org.springframework.modulith.events.Externalized;

import java.time.LocalDateTime;
import java.util.UUID;

@Externalized("sillyseal.events::platform.lobby.ready.pve.v1")
public record LobbyOfOnePlayerIsReadyToPlayPveEvent(
        LocalDateTime eventPit,
        String playerId,
        UUID lobbyId,
        String aiMode
) implements DomainEvent {

    public LobbyOfOnePlayerIsReadyToPlayPveEvent(String playerId, UUID lobbyId, String aiMode) {
        this(LocalDateTime.now(), playerId, lobbyId, aiMode);
    }

    public LobbyOfOnePlayerIsReadyToPlayPveEvent(LocalDateTime eventPit, String playerId, UUID lobbyId, String aiMode) {
        this.eventPit = eventPit;
        this.playerId = playerId;
        this.lobbyId = lobbyId;
        this.aiMode = aiMode;
    }

    @Override
    public LocalDateTime eventPit() {
        return eventPit;
    }
}
