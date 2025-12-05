package be.kdg.sillysealplatform.chessanticorruption.domain.value;

import java.util.Objects;

// a read-only copy of the game at the current state
public record ExternalGameSnapshot(
        ExternalPlayerName whitePlayer,
        ExternalPlayerName blackPlayer,
        String fen,
        ExternalGameStatus status
) {

    public ExternalGameSnapshot {
        Objects.requireNonNull(whitePlayer, "whitePlayer must not be null");
        Objects.requireNonNull(blackPlayer, "blackPlayer must not be null");
        requireNonBlank(fen, "fen");
        Objects.requireNonNull(status, "status must not be null");
    }

    private static void requireNonBlank(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " must not be blank");
        }
    }
}
