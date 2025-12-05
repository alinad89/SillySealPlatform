package be.kdg.sillysealplatform.chessanticorruption.domain.messages;

import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalGameId;
import be.kdg.sillysealplatform.chessanticorruption.domain.value.ExternalGameSnapshot;

import java.util.Objects;

public record GameUpdatedMessage(
        ExternalGameId gameId,
        ExternalGameSnapshot snapshot,
        GameUpdateType updateType
) {

    public GameUpdatedMessage {
        Objects.requireNonNull(gameId, "gameId must not be null");
        Objects.requireNonNull(snapshot, "snapshot must not be null");
        Objects.requireNonNull(updateType, "updateType must not be null");
    }
}
