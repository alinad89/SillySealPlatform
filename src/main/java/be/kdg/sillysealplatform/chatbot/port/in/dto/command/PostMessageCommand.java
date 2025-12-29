package be.kdg.sillysealplatform.chatbot.port.in.dto.command;

import be.kdg.sillysealplatform.chatbot.domain.value.id.ChatId;
import be.kdg.sillysealplatform.chatbot.domain.value.id.UserId;

public record PostMessageCommand(
        UserId user,
        String messageContent,
        ChatId chatId
) {
}
