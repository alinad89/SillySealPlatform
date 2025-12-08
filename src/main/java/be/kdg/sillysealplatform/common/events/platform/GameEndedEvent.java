package be.kdg.sillysealplatform.common.events.platform;

import be.kdg.sillysealplatform.common.events.EventPitDeserializer;
import be.kdg.sillysealplatform.common.events.DomainEvent;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import java.time.LocalDateTime;
import java.util.UUID;

public record GameEndedEvent(
        @JsonDeserialize(using = EventPitDeserializer.class)
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
        LocalDateTime eventPit,
        String sessionId,
        UUID lobbyId
) implements DomainEvent {
}
