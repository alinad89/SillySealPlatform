package be.kdg.sillysealplatform.chatbot.domain.value.id;

import java.util.UUID;

public record ChatId(
        UUID id
) {
    public static ChatId generate() {
        return new ChatId(UUID.randomUUID());
    }

    public static ChatId of(UUID id) {
        return new ChatId(id);
    }
}
