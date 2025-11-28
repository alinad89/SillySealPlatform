package be.kdg.sillysealplatform.common.events;

import org.springframework.modulith.events.Externalized;

import java.time.LocalDateTime;
import java.util.UUID;

@Externalized("sillyseal.events::developer.game.achievement.created.v1")
public record AchievementCreatedEvent(
        UUID gameId,
        UUID achievementId,
        String name,
        LocalDateTime eventPit
) implements DomainEvent {

    public AchievementCreatedEvent(UUID gameId, UUID achievementId, String name) {
        this(gameId, achievementId, name, LocalDateTime.now());
    }
}
