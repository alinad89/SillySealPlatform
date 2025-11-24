package be.kdg.sillysealplatform.chatbot.domain.value;

import be.kdg.sillysealplatform.chatbot.domain.value.id.UserId;

public record User(
        UserId userId,
        String username
) {
}
