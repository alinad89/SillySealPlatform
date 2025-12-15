package be.kdg.sillysealplatform.chessanticorruption.domain;

import be.kdg.sillysealplatform.common.events.DomainEvent;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Getter
public class LobbyProjection {

    private final UUID lobbyId;
    private final List<UUID> playerIds;
    private String externalGameSessionId;
    private final List<DomainEvent> domainEvents = new ArrayList<>();

    public LobbyProjection(UUID lobbyId, List<UUID> playerIds) {
        this.lobbyId = Objects.requireNonNull(lobbyId, "lobbyId must not be null");
        this.playerIds = Objects.requireNonNull(playerIds, "playerIds must not be null");
        if (playerIds.size() != 2) {
            throw new IllegalArgumentException("Lobby must have exactly 2 players");
        }
    }

    public void setExternalGameSessionId(String externalGameSessionId) {
        this.externalGameSessionId = externalGameSessionId;
    }

    public void addDomainEvent(DomainEvent event) {
        this.domainEvents.add(event);
    }

    public List<DomainEvent> getDomainEvents() {
        return List.copyOf(domainEvents);
    }

    public void clearDomainEvents() {
        this.domainEvents.clear();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LobbyProjection that = (LobbyProjection) o;
        return Objects.equals(lobbyId, that.lobbyId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(lobbyId);
    }
}
