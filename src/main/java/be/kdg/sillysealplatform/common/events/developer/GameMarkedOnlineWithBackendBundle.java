package be.kdg.sillysealplatform.common.events.developer;

import be.kdg.sillysealplatform.common.events.DomainEvent;
import org.springframework.modulith.events.Externalized;

import java.time.LocalDateTime;
import java.util.UUID;

@Externalized("sillyseal.events::developer.game.marked.online.with.backend.v1")
public record GameMarkedOnlineWithBackendBundle(
        UUID gameId,
        String gameName,
        String backendBundleUrl,
        LocalDateTime eventPit
) implements DomainEvent {

    public GameMarkedOnlineWithBackendBundle(UUID gameId, String gameName, String backendBundleUrl) {
        this(gameId, gameName, backendBundleUrl, LocalDateTime.now());
    }
}
