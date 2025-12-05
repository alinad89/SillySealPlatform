package be.kdg.sillysealplatform.chessanticorruption.domain.messages;

import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalGameEndState;
import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalGameId;

import java.util.Objects;

public record GameEndedMessage(
        ExternalGameId gameId,
        ExternalGameEndState endState
) {

    public GameEndedMessage {
        Objects.requireNonNull(gameId, "gameId must not be null");
        Objects.requireNonNull(endState, "endState must not be null");
    }
}
