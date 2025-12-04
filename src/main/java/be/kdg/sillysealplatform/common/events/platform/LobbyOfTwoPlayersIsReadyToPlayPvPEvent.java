package be.kdg.sillysealplatform.common.events.platform;

import be.kdg.sillysealplatform.common.events.DomainEvent;
import org.springframework.modulith.events.Externalized;

import java.time.LocalDateTime;
import java.util.UUID;

@Externalized("sillyseal.events::platform.lobby.ready.pvp.v1")
public record LobbyOfTwoPlayersIsReadyToPlayPvPEvent(
        LocalDateTime eventPit,
        UUID lobbyId,
        String player1IdpId,
        String player2IdpId
) implements DomainEvent {

    public LobbyOfTwoPlayersIsReadyToPlayPvPEvent(UUID lobbyId, String player1IdpId, String player2IdpId) {
        this(LocalDateTime.now(), lobbyId, player1IdpId, player2IdpId);
    }

    public LobbyOfTwoPlayersIsReadyToPlayPvPEvent(LocalDateTime eventPit, UUID lobbyId, String player1IdpId, String player2IdpId) {
        this.eventPit = eventPit;
        this.lobbyId = lobbyId;
        this.player1IdpId = player1IdpId;
        this.player2IdpId = player2IdpId;
    }

    @Override
    public LocalDateTime eventPit() {
        return eventPit;
    }
}
