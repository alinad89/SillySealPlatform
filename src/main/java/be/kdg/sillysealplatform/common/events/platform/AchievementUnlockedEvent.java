package be.kdg.sillysealplatform.common.events.platform;

import be.kdg.sillysealplatform.common.events.DomainEventWithCatalog;
import be.kdg.sillysealplatform.common.events.EventCatalog;

import java.time.LocalDateTime;

public record AchievementUnlockedEvent(
    LocalDateTime eventPit,
    EventCatalog eventCatalog,
    String subjectId,
    String achievementName,
    String developerApiKey
) implements DomainEventWithCatalog {
    public AchievementUnlockedEvent(LocalDateTime eventPit, EventCatalog eventCatalog, String subjectId, String achievementName, String developerApiKey) {
        this.eventPit = eventPit;
        this.eventCatalog = eventCatalog;
        this.subjectId = subjectId;
        this.achievementName = achievementName;
        this.developerApiKey = developerApiKey;
    }

    public AchievementUnlockedEvent(String subjectId, String achievementKey, String gameKey) {
        this(LocalDateTime.now(), EventCatalog.ACHIEVEMENT_UNLOCKED, subjectId, achievementKey, gameKey);
    }
}
