package be.kdg.sillysealplatform.platform.domain.value;

import java.util.UUID;

public record GameHistoryId(
        UUID id
) {
    public static GameHistoryId generate() {
        return new GameHistoryId(UUID.randomUUID());
    }

    public static GameHistoryId of(UUID id) {
        return new GameHistoryId(id);
    }

}
