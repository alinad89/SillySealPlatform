package be.kdg.sillysealplatform.common.events;

import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalAchievement;
import org.springframework.modulith.events.Externalized;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Externalized("sillyseal.events::chess.acl.game.registered.v1")
public record ChessGameRegisteredEvent(
        UUID registrationId,
        String name,
        String description,
        String rules,
        String version,
        List<String> tags,
        String frontendUrl,
        String thumbnailUrl,
        String coverImageUrl,
        List<AchievementPayload> availableAchievements,
        LocalDateTime eventPit
) implements DomainEvent {

    public record AchievementPayload(
            String code,
            String description,
            String iconUrl
    ) {
    }
}
