package be.kdg.sillysealplatform.chatbot.adapter.in.response;

import java.util.List;

public record ChatContentResponse(
    String chatName,
    List<MessageResponse> messages
) {
}

record MessageResponse(
        String content,
        boolean aiMessage
){}
