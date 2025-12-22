package be.kdg.sillysealplatform.common.events.platform;

import be.kdg.sillysealplatform.common.events.DomainEvent;
import be.kdg.sillysealplatform.common.events.EventPitDeserializer;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import org.springframework.modulith.events.Externalized;

import java.time.LocalDateTime;
import java.util.UUID;

@Externalized("sillyseal.events::sdk.game.started.v1")
public record GameStartedEvent(
        @JsonDeserialize(using = EventPitDeserializer.class)
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
        LocalDateTime eventPit,
        String sessionId,
        UUID lobbyId
) implements DomainEvent {
    public GameStartedEvent(String sessionId, UUID lobbyId) {
        this(LocalDateTime.now(), sessionId, lobbyId);
    }
}
