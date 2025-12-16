package be.kdg.sillysealplatform.common.events.platform;

import be.kdg.sillysealplatform.common.events.EventPitDeserializer;
import be.kdg.sillysealplatform.common.events.DomainEvent;
import be.kdg.sillysealplatform.platform.domain.enums.GameResult;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import org.springframework.modulith.events.Externalized;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Externalized("sillyseal.events::sdk.game.ended.v1")
public record GameEndedEvent(
        @JsonDeserialize(using = EventPitDeserializer.class)
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
        LocalDateTime eventPit,
        String sessionId,
        List<GameResultPayload> results,
        UUID lobbyId
) implements DomainEvent {

    public GameEndedEvent(String sessionId, UUID lobbyId, List<GameResultPayload> results) {
        this(LocalDateTime.now(),sessionId,results,lobbyId);
    }
}
