package be.kdg.sillysealplatform.chatbot.domain.value;


public record Message(
        boolean aiMessage,
        String content
) {
}
