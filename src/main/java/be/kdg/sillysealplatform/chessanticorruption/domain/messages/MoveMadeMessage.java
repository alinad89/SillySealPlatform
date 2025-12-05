package be.kdg.sillysealplatform.chessanticorruption.domain.messages;

import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalGameId;
import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalMove;
import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalPlayerName;

import java.util.Objects;

public record MoveMadeMessage(
        ExternalGameId gameId,
        ExternalMove move,
        ExternalPlayerName whitePlayer,
        ExternalPlayerName blackPlayer
) {

    public MoveMadeMessage {
        Objects.requireNonNull(gameId, "gameId must not be null");
        Objects.requireNonNull(move, "move must not be null");
        Objects.requireNonNull(whitePlayer, "whitePlayer must not be null");
        Objects.requireNonNull(blackPlayer, "blackPlayer must not be null");
    }
}
