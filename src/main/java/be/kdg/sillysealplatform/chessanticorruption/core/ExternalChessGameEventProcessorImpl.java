package be.kdg.sillysealplatform.chessanticorruption.core;

import be.kdg.sillysealplatform.chessanticorruption.domain.messages.GameCreatedMessage;
import be.kdg.sillysealplatform.chessanticorruption.domain.messages.GameUpdatedMessage;
import be.kdg.sillysealplatform.chessanticorruption.port.in.ExternalChessGameEventProcessor;
import be.kdg.sillysealplatform.chessanticorruption.port.out.LoadLobbyProjectionPort;
import be.kdg.sillysealplatform.chessanticorruption.port.out.SaveLobbyProjectionPort;
import be.kdg.sillysealplatform.common.events.platform.GameEndedEvent;
import be.kdg.sillysealplatform.common.events.platform.GameResultEnumPayload;
import be.kdg.sillysealplatform.common.events.platform.GameResultPayload;
import be.kdg.sillysealplatform.common.events.platform.GameStartedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class ExternalChessGameEventProcessorImpl implements ExternalChessGameEventProcessor {

    private final LoadLobbyProjectionPort loadLobbyProjectionPort;
    private final List<SaveLobbyProjectionPort> saveLobbyProjectionPorts;

    @Override
    @Transactional
    public void processGameCreated(GameCreatedMessage message) {
        log.info("Processing GameCreated for external game: {}", message.gameId().value());

        UUID whitePlayerId = parsePlayerId(message.snapshot().whitePlayer().value());
        UUID blackPlayerId = parsePlayerId(message.snapshot().blackPlayer().value());

        handleGameStart(message.gameId().value(), whitePlayerId, blackPlayerId);
    }

    @Override
    @Transactional
    public void processGameUpdated(GameUpdatedMessage message) {
        log.info("Processing GameUpdated for external game: {}", message.gameId().value());

        UUID whitePlayerId = parsePlayerId(message.snapshot().whitePlayer().value());
        UUID blackPlayerId = parsePlayerId(message.snapshot().blackPlayer().value());

        handleGameStart(message.gameId().value(), whitePlayerId, blackPlayerId);
    }

    private void handleGameStart(UUID sessionId, UUID whitePlayerId, UUID blackPlayerId) {
        loadLobbyProjectionPort.findByPlayerIds(whitePlayerId, blackPlayerId).ifPresentOrElse(
                lobby -> {
                    log.info("Found lobby {} for external game session {}, starting game",
                            lobby.getLobbyId(), sessionId);

                    // Check if this lobby already has a session ID (meaning it was already processed)
                    if (lobby.getExternalGameSessionId() != null && !lobby.getExternalGameSessionId().isBlank()) {
                        log.info("Lobby {} already has session ID {}, ignoring duplicate game start event for session {}",
                                lobby.getLobbyId(), lobby.getExternalGameSessionId(), sessionId);
                        return;
                    }

                    // Store the external session ID for later retrieval when game ends
                    lobby.setExternalGameSessionId(sessionId.toString());

                    // sessionId = external game's gameId, lobbyId = our internal lobby ID
                    GameStartedEvent event = new GameStartedEvent(
                            sessionId.toString(),
                            lobby.getLobbyId()
                    );
                    lobby.addDomainEvent(event);

                    saveLobbyProjectionPorts.forEach(port -> port.save(lobby));
                    log.info("Published GameStartedEvent for lobby {}", lobby.getLobbyId());
                },
                () -> log.info("No lobby projection found for players {} and {} - already processed, ignoring",
                        whitePlayerId, blackPlayerId)
        );
    }

    @Override
    @Transactional
    public void processGameEnded(String sessionId, String winner, String blackPlayerId, String whitePlayerId) {
        log.info("Processing GameEnded for external game session: {}", sessionId);

        UUID sessionUuid = parseUuid(sessionId, "session ID");
        loadLobbyProjectionPort.findBySessionId(sessionUuid).ifPresentOrElse(
                lobby -> {
                    log.info("Found lobby {} for external game session {}, ending game",
                            lobby.getLobbyId(), sessionId);

                    List<GameResultPayload> results = buildResultPayloads(sessionId, winner, whitePlayerId, blackPlayerId);
                    GameEndedEvent event = new GameEndedEvent(
                            sessionId,
                            lobby.getLobbyId(),
                            results
                    );
                    lobby.addDomainEvent(event);

                    saveLobbyProjectionPorts.forEach(port -> port.save(lobby));
                    log.info("Published GameEndedEvent for lobby {}", lobby.getLobbyId());

                    // Now delete the projection since the game is over
                    saveLobbyProjectionPorts.forEach(port -> port.deleteByLobbyId(lobby.getLobbyId()));
                    log.info("Deleted lobby projection for lobby {}", lobby.getLobbyId());
                },
                () -> log.warn("No lobby projection found for session {} - may have already been processed",
                        sessionId)
        );
    }

    private UUID parsePlayerId(String playerName) {
        return parseUuid(playerName, "player ID");
    }

    private UUID parseUuid(String value, String fieldName) {
        try {
            return UUID.fromString(value);
        } catch (IllegalArgumentException e) {
            log.error("Failed to parse {} from: {}", fieldName, value);
            throw new IllegalArgumentException(fieldName + " must be a valid UUID", e);
        }
    }

    private List<GameResultPayload> buildResultPayloads(String sessionId, String winner, String whitePlayerId, String blackPlayerId) {
        String normalizedWinner = winner == null ? "" : winner.trim().toUpperCase(Locale.ROOT);

        switch (normalizedWinner) {
            case "WHITE" -> {
                return List.of(
                        new GameResultPayload(whitePlayerId, GameResultEnumPayload.WIN),
                        new GameResultPayload(blackPlayerId, GameResultEnumPayload.LOSS)
                );
            }
            case "BLACK" -> {
                return List.of(
                        new GameResultPayload(blackPlayerId, GameResultEnumPayload.WIN),
                        new GameResultPayload(whitePlayerId, GameResultEnumPayload.LOSS)
                );
            }
            case "DRAW", "" -> {
                return List.of(
                        new GameResultPayload(whitePlayerId, GameResultEnumPayload.DRAW),
                        new GameResultPayload(blackPlayerId, GameResultEnumPayload.DRAW)
                );
            }
            default -> {
                log.warn("Unknown winner '{}' for session {}, defaulting to draw results", winner, sessionId);
                return List.of(
                        new GameResultPayload(whitePlayerId, GameResultEnumPayload.DRAW),
                        new GameResultPayload(blackPlayerId, GameResultEnumPayload.DRAW)
                );
            }
        }
    }
}
