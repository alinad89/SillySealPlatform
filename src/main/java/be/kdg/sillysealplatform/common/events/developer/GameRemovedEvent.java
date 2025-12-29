package be.kdg.sillysealplatform.common.events.developer;

import be.kdg.sillysealplatform.common.events.DomainEvent;
import org.springframework.modulith.events.Externalized;

import java.time.LocalDateTime;
import java.util.UUID;

@Externalized("sillyseal.events::developer.game.removed.v1")
public record GameRemovedEvent(
        UUID gameId,
        String name,
        UUID developerId,
        LocalDateTime eventPit
) implements DomainEvent {

    public GameRemovedEvent(UUID gameId, String name, UUID developerId) {
        this(gameId, name, developerId, LocalDateTime.now());
    }
}
