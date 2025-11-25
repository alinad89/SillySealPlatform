package be.kdg.sillysealplatform.common.events.chatbot;

import be.kdg.sillysealplatform.common.events.DomainEvent;
import org.springframework.modulith.events.Externalized;

import java.time.LocalDateTime;
import java.util.UUID;

@Externalized("sillyseal.events::chatbot.user.message.sent.v1")
public record MessageToChatbotSentEvent(
        UUID chatId,
        UUID userId,
        String chatName,
        String text,
        LocalDateTime timestamp
) implements DomainEvent {

    public MessageToChatbotSentEvent(UUID chatId, UUID userId, String chatName, String text) {
        this(chatId, userId, chatName, text, LocalDateTime.now());
    }

    @Override
    public LocalDateTime eventPit() {
        return timestamp;
    }
}
