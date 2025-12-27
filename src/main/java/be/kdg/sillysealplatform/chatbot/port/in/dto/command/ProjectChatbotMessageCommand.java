package be.kdg.sillysealplatform.chatbot.port.in.dto.command;

import be.kdg.sillysealplatform.chatbot.domain.value.id.ChatId;

public record ProjectChatbotMessageCommand(
        ChatId chatId,
        String chatName,
        String messageContent
) {
}
