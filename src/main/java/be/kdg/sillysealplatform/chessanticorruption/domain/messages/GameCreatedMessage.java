package be.kdg.sillysealplatform.chessanticorruption.domain.messages;

import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalGameId;
import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalGameSnapshot;

import java.util.Objects;

public record GameCreatedMessage(
        ExternalGameId gameId,
        ExternalGameSnapshot snapshot
) {

    public GameCreatedMessage {
        Objects.requireNonNull(gameId, "gameId must not be null");
        Objects.requireNonNull(snapshot, "snapshot must not be null");
    }
}
