package be.kdg.sillysealplatform.developer.domain;

import java.util.UUID;

public record DeveloperApiKey(
        UUID key
) {
    public static DeveloperApiKey generate() {
        return new DeveloperApiKey(UUID.randomUUID());
    }

    public static DeveloperApiKey generateForExternalGame() {
        return new DeveloperApiKey(UUID.randomUUID());
    }
}
