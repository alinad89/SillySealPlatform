package be.kdg.sillysealplatform.chessanticorruption.adapter.in.amqp;

import be.kdg.sillysealplatform.chessanticorruption.domain.messages.GameRegisteredMessage;
import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalAchievement;
import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalAchievementCode;
import be.kdg.sillysealplatform.chessanticorruption.port.in.GameRegisteredIngestionPort;
import be.kdg.sillysealplatform.config.RabbitMQSetup;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import lombok.extern.slf4j.Slf4j;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.UUID;

@Component
@Slf4j
public class GameRegisteredListener {

    private final GameRegisteredIngestionPort processor;

    public GameRegisteredListener(GameRegisteredIngestionPort processor) {
        this.processor = processor;
    }

    @RabbitListener(
            queues = RabbitMQSetup.DEFAULT_GAME_REGISTERED_QUEUE
    )
    public void onMessage(GameRegisteredPayload payload) {
        // The test.queue receives ALL messages from the chess game exchange
        // Filter to only process GAME_REGISTERED messages
        if (!"GAME_REGISTERED".equals(payload.messageType())) {
            log.debug("Ignoring message with type '{}' - not a GAME_REGISTERED message", payload.messageType());
            return;
        }

        log.info(
                "Consuming chess ACL registration message: registrationId={}, gameId={}, achievements={}",
                payload.registrationId(),
                payload.availableAchievements() == null ? 0 : payload.availableAchievements().size()
        );

        if (payload.registrationId() == null || payload.registrationId().isBlank()) {
            log.error("Received GameRegistered message with null or blank registrationId. Full payload: {}", payload);
            throw new IllegalArgumentException("registrationId is required but was null or blank");
        }

        GameRegisteredMessage domainMessage = toDomainMessage(payload);
        processor.process(domainMessage);
    }

    private GameRegisteredMessage toDomainMessage(GameRegisteredPayload payload) {
        UUID registrationId;
        try {
            registrationId = UUID.fromString(payload.registrationId());
        } catch (IllegalArgumentException e) {
            log.error("Failed to parse registrationId '{}' as UUID", payload.registrationId(), e);
            throw new IllegalArgumentException("registrationId must be a valid UUID: " + payload.registrationId(), e);
        }

        List<ExternalAchievement> achievements = payload.availableAchievements() == null
                ? List.of()
                : payload.availableAchievements()
                .stream()
                .map(a -> new ExternalAchievement(
                        ExternalAchievementCode.of(a.code()),
                        a.description(),
                        payload.pictureUrl()
                ))
                .toList();

        return new GameRegisteredMessage(
                registrationId,
                payload.frontendUrl(),
                payload.pictureUrl(),
                achievements,
                parseTimestamp(payload.timestamp())
        );
    }

    private Instant parseTimestamp(String rawTimestamp) {
        if (rawTimestamp == null || rawTimestamp.isBlank()) {
            return Instant.now();
        }
        try {
            return Instant.parse(rawTimestamp);
        } catch (DateTimeParseException ex) {
            try {
                LocalDateTime parsedLocalTime = LocalDateTime.parse(rawTimestamp);
                return parsedLocalTime.toInstant(ZoneOffset.UTC);
            } catch (DateTimeParseException nestedEx) {
                log.warn("Failed to parse timestamp '{}', defaulting to now", rawTimestamp, nestedEx);
                return Instant.now();
            }
        }
    }
}
