package be.kdg.sillysealplatform.common.events.developer;

import be.kdg.sillysealplatform.common.events.DomainEvent;
import be.kdg.sillysealplatform.common.events.SelfPlayDifficulty;
import org.springframework.modulith.events.Externalized;

import java.time.LocalDateTime;
import java.util.UUID;

@Externalized("sillyseal.events::developer.game.selfplay.requested.v1")
public record GameSelfPlayRequestedEvent(
        UUID eventId,
        UUID gameId,
        Integer episodes,
        be.kdg.sillysealplatform.common.events.SelfPlayDifficulty playerOneDifficulty,
        be.kdg.sillysealplatform.common.events.SelfPlayDifficulty playerTwoDifficulty,
        MctsConfig mctsConfig,
        LocalDateTime eventPit
) implements DomainEvent {

    public GameSelfPlayRequestedEvent(UUID gameId, Integer episodes, SelfPlayDifficulty playerOneDifficulty,
                                      SelfPlayDifficulty playerTwoDifficulty, MctsConfig mctsConfig) {
        this(
                UUID.randomUUID(),
                gameId,
                episodes,
                playerOneDifficulty,
                playerTwoDifficulty,
                mctsConfig,
                LocalDateTime.now()
        );
    }

    @Override
    public LocalDateTime eventPit() {
        return eventPit;
    }
}
