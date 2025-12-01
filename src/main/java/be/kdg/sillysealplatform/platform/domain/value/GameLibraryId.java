package be.kdg.sillysealplatform.platform.domain.value;

import java.util.UUID;

public record GameLibraryId(
        UUID id
) {
    public static GameLibraryId random() {
        return new GameLibraryId(UUID.randomUUID());
    }
}
