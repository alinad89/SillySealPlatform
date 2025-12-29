package be.kdg.sillysealplatform.platform.domain.value;

import java.util.UUID;

public record GameLibraryId(
        UUID id
) {
    public static GameLibraryId generate() {
        return new GameLibraryId(UUID.randomUUID());
    }

    public static GameLibraryId of(UUID id) {
        return new GameLibraryId(id);
    }

}
