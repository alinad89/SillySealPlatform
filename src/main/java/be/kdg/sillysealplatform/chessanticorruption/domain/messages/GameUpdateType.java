package be.kdg.sillysealplatform.chessanticorruption.domain.messages;

public enum GameUpdateType {
    PLAYERS,
    UNKNOWN;

    public static GameUpdateType from(String raw) {
        if (raw == null) {
            return UNKNOWN;
        }
        return switch (raw.trim().toUpperCase()) {
            case "PLAYERS" -> PLAYERS;
            default -> UNKNOWN;
        };
    }
}
