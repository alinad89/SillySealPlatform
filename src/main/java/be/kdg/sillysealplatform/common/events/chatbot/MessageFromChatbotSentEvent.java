package be.kdg.sillysealplatform.common.events.chatbot;

import be.kdg.sillysealplatform.common.events.DomainEvent;
import org.springframework.modulith.events.Externalized;

import java.time.LocalDateTime;
import java.util.UUID;

@Externalized("sillyseal.events::chatbot.chatbot.message.sent.v1")
public record MessageFromChatbotSentEvent(
        UUID chatId,
        UUID userId,
        String chatName,
        String text,
        LocalDateTime timestamp
) implements DomainEvent {

    public MessageFromChatbotSentEvent(UUID chatId, UUID userId, String chatName, String text) {
        this(chatId, userId, chatName, text, LocalDateTime.now());
    }

    @Override
    public LocalDateTime eventPit() {
        return timestamp;
    }
}
