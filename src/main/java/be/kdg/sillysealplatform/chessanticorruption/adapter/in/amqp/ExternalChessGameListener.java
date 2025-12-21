package be.kdg.sillysealplatform.chessanticorruption.adapter.in.amqp;

import be.kdg.sillysealplatform.chessanticorruption.domain.messages.GameCreatedMessage;
import be.kdg.sillysealplatform.chessanticorruption.domain.messages.GameUpdateType;
import be.kdg.sillysealplatform.chessanticorruption.domain.messages.GameUpdatedMessage;
import be.kdg.sillysealplatform.chessanticorruption.domain.messages.GameRegisteredMessage;
import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalGameId;
import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalGameSnapshot;
import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalGameStatus;
import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalAchievement;
import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalAchievementCode;
import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalPlayerName;
import be.kdg.sillysealplatform.chessanticorruption.port.in.ExternalChessGameEventProcessor;
import be.kdg.sillysealplatform.chessanticorruption.port.in.GameRegisteredIngestionPort;
import be.kdg.sillysealplatform.common.events.EventCatalog;
import be.kdg.sillysealplatform.common.events.platform.AchievementUnlockedEvent;
import be.kdg.sillysealplatform.config.RabbitMQSetup;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class ExternalChessGameListener {

    private final ExternalChessGameEventProcessor processor;
    private final GameRegisteredIngestionPort gameRegisteredProcessor;
    private final ObjectMapper objectMapper;
    private final RabbitTemplate rabbitTemplate;

    @RabbitListener(
            queues = RabbitMQSetup.DEFAULT_CHESS_GAME_EVENTS_QUEUE
    )
    public void onMessage(Map<String, Object> message) {
        String messageType = (String) message.get("messageType");
        if (messageType == null) {
            messageType = deduceMessageType(message);
            log.debug("Deducted chess message type '{}' from payload keys {}", messageType, message.keySet());
        }

        if (messageType == null) {
            log.warn("Received message without messageType field");
            return;
        }

        switch (messageType) {
            case "GAME_CREATED" -> {
                GameCreatedPayload payload = objectMapper.convertValue(message, GameCreatedPayload.class);
                log.info("Received GameCreated message for game: {}", payload.gameId());
                GameCreatedMessage domainMessage = toGameCreatedDomainMessage(payload);
                processor.processGameCreated(domainMessage);
            }
            case "GAME_UPDATED" -> {
                GameUpdatedPayload payload = objectMapper.convertValue(message, GameUpdatedPayload.class);
                log.info("Received GameUpdated message for game: {}, updateType: {}", payload.gameId(), payload.updateType());
                GameUpdatedMessage domainMessage = toGameUpdatedDomainMessage(payload);
                processor.processGameUpdated(domainMessage);
            }
            case "GAME_ENDED" -> {
                GameEndedPayload payload = objectMapper.convertValue(message, GameEndedPayload.class);
                log.info("Received GameEnded message for game: {}, winner: {}", payload.gameId(), payload.winner());
                processor.processGameEnded(payload.gameId(), payload.winner(),payload.blackPlayerId(),
                        payload.whitePlayerId());
            }
            case "GAME_REGISTERED" -> {
                GameRegisteredPayload payload = objectMapper.convertValue(message, GameRegisteredPayload.class);
                log.info("Received GameRegistered message for registrationId: {}", payload.registrationId());
                GameRegisteredMessage domainMessage = toGameRegisteredDomainMessage(payload);
                gameRegisteredProcessor.process(domainMessage);
            }
            case "MOVE_MADE" -> {
                // We don't process move events
                log.debug("Ignoring MOVE_MADE message - not relevant for game lifecycle");
            }
            case "ACHIEVEMENT_ACQUIRED" -> {
                AchievementAcquiredPayload payload = objectMapper.convertValue(message, AchievementAcquiredPayload.class);
                String gameId = payload.resolvedGameId();
                String playerId = payload.resolvedPlayerId();
                String achievementType = payload.resolvedAchievementType();
                if (gameId == null || playerId == null || achievementType == null
                        || gameId.isBlank() || playerId.isBlank() || achievementType.isBlank()) {
                    log.warn("Skipping ACHIEVEMENT_ACQUIRED message due to missing fields: {}", message.keySet());
                    return;
                }
                AchievementUnlockedEvent event = toAchievementUnlockedEvent(payload);
                rabbitTemplate.convertAndSend(RabbitMQSetup.ACHIEVEMENT_UNLOCKED_QUEUE, event);
                log.info("Published AchievementUnlocked event for game: {}, player: {}, achievement: {}",
                        gameId, playerId, achievementType);
            }
            default -> log.warn("Unknown message type: {}", messageType);
        }
    }

    private GameCreatedMessage toGameCreatedDomainMessage(GameCreatedPayload payload) {
        ExternalGameId gameId = ExternalGameId.fromString(payload.gameId());
        String whitePlayerId = firstNonNull(payload.whitePlayerId(), payload.whitePlayer(), payload.whitePlayerName());
        String blackPlayerId = firstNonNull(payload.blackPlayerId(), payload.blackPlayer(), payload.blackPlayerName());
        ExternalGameSnapshot snapshot = new ExternalGameSnapshot(
                ExternalPlayerName.of(whitePlayerId),
                ExternalPlayerName.of(blackPlayerId),
                payload.currentFen(),
                ExternalGameStatus.valueOf(payload.status())
        );
        return new GameCreatedMessage(gameId, snapshot);
    }

    private GameUpdatedMessage toGameUpdatedDomainMessage(GameUpdatedPayload payload) {
        ExternalGameId gameId = ExternalGameId.fromString(payload.gameId());
        String whitePlayerId = firstNonNull(payload.whitePlayerId(), payload.whitePlayer(), payload.whitePlayerName());
        String blackPlayerId = firstNonNull(payload.blackPlayerId(), payload.blackPlayer(), payload.blackPlayerName());
        ExternalGameSnapshot snapshot = new ExternalGameSnapshot(
                ExternalPlayerName.of(whitePlayerId),
                ExternalPlayerName.of(blackPlayerId),
                payload.currentFen(),
                ExternalGameStatus.valueOf(payload.status())
        );
        GameUpdateType updateType = GameUpdateType.valueOf(payload.updateType());
        return new GameUpdatedMessage(gameId, snapshot, updateType);
    }

    private GameRegisteredMessage toGameRegisteredDomainMessage(GameRegisteredPayload payload) {
        UUID registrationId = parseRegistrationId(payload.registrationId());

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

    private AchievementUnlockedEvent toAchievementUnlockedEvent(AchievementAcquiredPayload payload) {
        LocalDateTime eventPit = LocalDateTime.ofInstant(parseTimestamp(payload.timestamp()), ZoneOffset.UTC);
        return new AchievementUnlockedEvent(
                eventPit,
                EventCatalog.ACHIEVEMENT_UNLOCKED,
                payload.resolvedPlayerId(),
                payload.resolvedAchievementType(),
                payload.resolvedGameId()
        );
    }

    private UUID parseRegistrationId(String rawId) {
        try {
            return UUID.fromString(rawId);
        } catch (IllegalArgumentException e) {
            log.error("Failed to parse registrationId '{}' as UUID", rawId, e);
            throw new IllegalArgumentException("registrationId must be a valid UUID: " + rawId, e);
        }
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

    private String deduceMessageType(Map<String, Object> message) {
        if (hasAnyKey(message, "registrationId", "registration_id")) {
            return "GAME_REGISTERED";
        }
        if (hasAnyKey(message, "endReason", "end_reason", "winner", "finalFen", "final_fen")) {
            return "GAME_ENDED";
        }
        if (hasAnyKey(message, "updateType", "update_type")) {
            return "GAME_UPDATED";
        }
        if (hasAnyKey(message, "fromSquare", "from_square", "toSquare", "to_square")) {
            return "MOVE_MADE";
        }
        if (hasAnyKey(message, "achievementType", "achievement_type", "achievementDescription", "achievement_description")) {
            return "ACHIEVEMENT_ACQUIRED";
        }
        if (hasAnyKey(message, "gameId", "game_id") && hasAnyKey(message, "currentFen", "current_fen")) {
            return "GAME_CREATED";
        }
        return null;
    }

    private boolean hasAnyKey(Map<String, Object> message, String... keys) {
        for (String key : keys) {
            if (message.containsKey(key)) {
                return true;
            }
        }
        return false;
    }

    private String firstNonNull(String primary, String secondary, String tertiary) {
        if (primary != null && !primary.isBlank()) {
            return primary;
        }
        if (secondary != null && !secondary.isBlank()) {
            return secondary;
        }
        if (tertiary != null && !tertiary.isBlank()) {
            return tertiary;
        }
        throw new IllegalArgumentException("Player identifier is missing");
    }
}
