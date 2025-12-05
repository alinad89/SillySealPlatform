package be.kdg.sillysealplatform.chessanticorruption.domain.value;

import java.util.Objects;

public record ExternalGameEndState(
        ExternalPlayerName whitePlayer,
        ExternalPlayerName blackPlayer,
        String finalFen,
        GameEndReason endReason,
        GameWinner winner,
        int totalMoves
) {

    public ExternalGameEndState {
        Objects.requireNonNull(whitePlayer, "whitePlayer must not be null");
        Objects.requireNonNull(blackPlayer, "blackPlayer must not be null");
        requireNonBlank(finalFen, "finalFen");
        Objects.requireNonNull(endReason, "endReason must not be null");
        Objects.requireNonNull(winner, "winner must not be null");
        if (totalMoves < 0) {
            throw new IllegalArgumentException("totalMoves must not be negative");
        }
    }

    private static void requireNonBlank(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " must not be blank");
        }
    }
}
