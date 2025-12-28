package be.kdg.sillysealplatform.chatbot.domain.value.id;

import java.util.UUID;

public record UserId(
        UUID id
) {
    public static UserId generate() {
        return new UserId(UUID.randomUUID());
    }

    public static UserId of(UUID id) {
        return new UserId(id);
    }
}
