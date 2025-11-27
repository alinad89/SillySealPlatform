package be.kdg.sillysealplatform.chatbot.port.in.queries;

import be.kdg.sillysealplatform.chatbot.domain.value.id.ChatId;
import be.kdg.sillysealplatform.chatbot.domain.value.id.UserId;

public record GetChatContentQuery(
        UserId userId,
        ChatId chatId
) {
}
