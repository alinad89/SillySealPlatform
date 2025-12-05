package be.kdg.sillysealplatform.chessanticorruption.adapter.in.amqp;

import be.kdg.sillysealplatform.chessanticorruption.config.ChessAclRabbitConfig;
import be.kdg.sillysealplatform.chessanticorruption.domain.messages.GameRegisteredMessage;
import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalAchievement;
import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalAchievementCode;
import be.kdg.sillysealplatform.chessanticorruption.port.in.GameRegisteredIngestionPort;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.UUID;

@Component
public class GameRegisteredListener {

    private final GameRegisteredIngestionPort processor;

    public GameRegisteredListener(GameRegisteredIngestionPort processor) {
        this.processor = processor;
    }

    @RabbitListener(
            queues = "${CHESS_GAME_REGISTERED_QUEUE:" + ChessAclRabbitConfig.DEFAULT_GAME_REGISTERED_QUEUE + "}",
            containerFactory = "chessListenerContainerFactory"
    )
    public void onMessage(GameRegisteredPayload payload) {
        GameRegisteredMessage domainMessage = toDomainMessage(payload);
        processor.process(domainMessage);
    }

    private GameRegisteredMessage toDomainMessage(GameRegisteredPayload payload) {
        UUID registrationId = UUID.fromString(payload.registrationId());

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
            return Instant.now();
        }
    }
}
