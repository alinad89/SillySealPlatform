package be.kdg.sillysealplatform.common.events.platform;

import be.kdg.sillysealplatform.common.events.DomainEvent;
import org.springframework.modulith.events.Externalized;

import java.time.LocalDateTime;
import java.util.UUID;

public record PlayerRegisteredEvent(
        UUID playerId,
        String sub,
        String username,
        String email,
        LocalDateTime eventPit
) implements DomainEvent {

    public PlayerRegisteredEvent(UUID playerId, String sub, String username, String email) {
        this(playerId, sub, username, email, LocalDateTime.now());
    }
}
