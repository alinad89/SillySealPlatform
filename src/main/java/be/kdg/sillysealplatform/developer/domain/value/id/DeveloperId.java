package be.kdg.sillysealplatform.developer.domain.value.id;

import java.util.UUID;

public record DeveloperId(
        UUID id
) {
    public static DeveloperId generate() {
        return new DeveloperId(UUID.randomUUID());
    }

    public static DeveloperId of(UUID id) {
        return new DeveloperId(id);
    }
}
