package be.kdg.sillysealplatform.chatbot.port.in.command;

import be.kdg.sillysealplatform.chatbot.domain.value.id.ChatId;

public record ProjectChatbotMessageCommand(
        ChatId chatId,
        String chatName,
        String messageContent
) {
}
