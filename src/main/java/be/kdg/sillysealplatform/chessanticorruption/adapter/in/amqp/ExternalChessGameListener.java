package be.kdg.sillysealplatform.chessanticorruption.adapter.in.amqp;

import be.kdg.sillysealplatform.chessanticorruption.config.ChessAclRabbitConfig;
import be.kdg.sillysealplatform.chessanticorruption.domain.messages.GameCreatedMessage;
import be.kdg.sillysealplatform.chessanticorruption.domain.messages.GameUpdateType;
import be.kdg.sillysealplatform.chessanticorruption.domain.messages.GameUpdatedMessage;
import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalGameId;
import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalGameSnapshot;
import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalGameStatus;
import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalPlayerName;
import be.kdg.sillysealplatform.chessanticorruption.port.in.ExternalChessGameEventProcessor;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
@Slf4j
public class ExternalChessGameListener {

    private final ExternalChessGameEventProcessor processor;
    private final ObjectMapper objectMapper;

    @RabbitListener(
            queues = "${CHESS_GAME_EVENTS_QUEUE:" + ChessAclRabbitConfig.DEFAULT_CHESS_GAME_EVENTS_QUEUE + "}",
            containerFactory = "chessListenerContainerFactory"
    )
    public void onMessage(Map<String, Object> message) {
        String messageType = (String) message.get("messageType");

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
            default -> log.warn("Unknown message type: {}", messageType);
        }
    }

    private GameCreatedMessage toGameCreatedDomainMessage(GameCreatedPayload payload) {
        ExternalGameId gameId = ExternalGameId.fromString(payload.gameId());
        ExternalGameSnapshot snapshot = new ExternalGameSnapshot(
                ExternalPlayerName.of(payload.whitePlayer()),
                ExternalPlayerName.of(payload.blackPlayer()),
                payload.currentFen(),
                ExternalGameStatus.valueOf(payload.status())
        );
        return new GameCreatedMessage(gameId, snapshot);
    }

    private GameUpdatedMessage toGameUpdatedDomainMessage(GameUpdatedPayload payload) {
        ExternalGameId gameId = ExternalGameId.fromString(payload.gameId());
        ExternalGameSnapshot snapshot = new ExternalGameSnapshot(
                ExternalPlayerName.of(payload.whitePlayer()),
                ExternalPlayerName.of(payload.blackPlayer()),
                payload.currentFen(),
                ExternalGameStatus.valueOf(payload.status())
        );
        GameUpdateType updateType = GameUpdateType.valueOf(payload.updateType());
        return new GameUpdatedMessage(gameId, snapshot, updateType);
    }
}
