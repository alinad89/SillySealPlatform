package be.kdg.sillysealplatform.chatbot.domain.value;


import java.time.LocalDateTime;

public record Message(
        boolean aiMessage,
        String content,
        LocalDateTime time
) {
}
