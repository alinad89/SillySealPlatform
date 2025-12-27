package be.kdg.sillysealplatform.chessanticorruption.domain.policy;

import be.kdg.sillysealplatform.chessanticorruption.domain.messages.GameRegisteredMessage;
import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalAchievement;
import be.kdg.sillysealplatform.common.events.developer.ExternalGameSubmittedEvent;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;

@Component
public final class GameRegisteredPolicy {

    public ExternalGameSubmittedEvent translate(GameRegisteredMessage message) {
        LocalDateTime eventTime = LocalDateTime.ofInstant(message.occurredAt(), ZoneOffset.UTC);

        String iconUrl = message.pictureUrl();

        List<ExternalGameSubmittedEvent.AchievementPayload> achievementPayloads =
                message.availableAchievements().stream()
                        .map(external -> toPayload(external, iconUrl))
                        .toList();

        return new ExternalGameSubmittedEvent(
                message.registrationId(),
                "Chess",
                "The best chess game to exist",
                "If you play well - you get to survive, otherwise...",
                "1.0",
                List.of("BRAIN_TEASER"),
                message.frontendUrl(),
                message.pictureUrl(),
                message.pictureUrl(),
                achievementPayloads,
                eventTime
        );
    }

    private ExternalGameSubmittedEvent.AchievementPayload toPayload(
            ExternalAchievement external,
            String iconUrl
    ) {
        String code = external.code().value();
        return new ExternalGameSubmittedEvent.AchievementPayload(
                code,
                external.description(),
                iconUrl
        );
    }
}
