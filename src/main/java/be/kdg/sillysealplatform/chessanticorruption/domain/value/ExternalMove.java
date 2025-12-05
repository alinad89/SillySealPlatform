package be.kdg.sillysealplatform.chessanticorruption.domain.value;

import java.util.Objects;

public record ExternalMove(
        String fromSquare,
        String toSquare,
        String sanNotation,
        String fenAfterMove,
        int moveNumber,
        PlayerSide playerSide
) {

    public ExternalMove {
        requireNonBlank(fromSquare, "fromSquare");
        requireNonBlank(toSquare, "toSquare");
        requireNonBlank(sanNotation, "sanNotation");
        requireNonBlank(fenAfterMove, "fenAfterMove");
        if (moveNumber <= 0) {
            throw new IllegalArgumentException("moveNumber must be positive");
        }
        Objects.requireNonNull(playerSide, "playerSide must not be null");
    }

    private static void requireNonBlank(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " must not be blank");
        }
    }
}
