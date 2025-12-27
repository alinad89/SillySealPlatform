package be.kdg.sillysealplatform.common.events.developer;

import be.kdg.sillysealplatform.common.events.DomainEvent;
import org.springframework.modulith.events.Externalized;

import java.time.LocalDateTime;
import java.util.UUID;

@Externalized("sillyseal.events::developer.game.backend.uploaded.v1")
public record GameBackendBundleUploadedEvent(
        UUID gameId,
        String zipUrl,
        LocalDateTime eventPit
) implements DomainEvent {

    public GameBackendBundleUploadedEvent(UUID gameId, String zipUrl) {
        this(gameId, zipUrl, LocalDateTime.now());
    }
}
