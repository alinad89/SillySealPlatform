package be.kdg.sillysealplatform.common.events.platform;

import be.kdg.sillysealplatform.common.events.DomainEvent;
import org.springframework.modulith.events.Externalized;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Externalized("sillyseal.events::platform.game.published.v1")
public record GamePublishedEvent(
        UUID id,
        String name,
        String description,
        String thumbnail,
        String coverImageUrl,
        String rules,
        String shortDescription,
        List<String> tags,
        String version,
        List<AchievementEventPayload> achievements,
        String url,
        boolean external,
        GamePricePayload price,
        LocalDateTime eventPit
) implements DomainEvent {

    public GamePublishedEvent(
            UUID id,
            String name,
            String description,
            String thumbnail,
            String coverImageUrl,
            String rules,
            String shortDescription,
            List<String> tags,
            String version,
            List<AchievementEventPayload> achievements,
            String url,
            boolean external,
            GamePricePayload price
    ) {
        this(
                id,
                name,
                description,
                thumbnail,
                coverImageUrl,
                rules,
                shortDescription,
                tags,
                version,
                achievements,
                url,
                external,
                price,
                LocalDateTime.now()
        );
    }
}
