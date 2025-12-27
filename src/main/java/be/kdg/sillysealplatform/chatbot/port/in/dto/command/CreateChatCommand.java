package be.kdg.sillysealplatform.chatbot.port.in.dto.command;

import be.kdg.sillysealplatform.chatbot.domain.value.id.UserId;

import java.util.UUID;

public record CreateChatCommand(
        UserId user,
        String messageContent
) {
}
