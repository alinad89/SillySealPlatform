package be.kdg.sillysealplatform.chatbot.adapter.in.response;

import java.util.List;

public record ChatContentResponse(
    String id,
    String chatName,
    List<MessageResponse> messages
) {
}

