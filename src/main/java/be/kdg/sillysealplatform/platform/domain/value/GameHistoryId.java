package be.kdg.sillysealplatform.platform.domain.value;

import java.util.UUID;

public record GameHistoryId(
        UUID id
) {
    public static GameHistoryId random() {
        return new GameHistoryId(UUID.randomUUID());
    }
}
