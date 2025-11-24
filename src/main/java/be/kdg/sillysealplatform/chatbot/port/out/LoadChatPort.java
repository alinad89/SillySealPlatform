package be.kdg.sillysealplatform.chatbot.port.out;

import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.domain.value.id.ChatId;

public interface LoadChatPort {
    Chat findById(ChatId chatId);
}
