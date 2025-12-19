package be.kdg.sillysealplatform.chatbot.port.out.chat;

import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.domain.value.id.ChatId;
import be.kdg.sillysealplatform.chatbot.domain.value.id.UserId;
import java.util.List;

public interface LoadChatPort {
    Chat findById(ChatId chatId);
    List<Chat> findAllByUserId(UserId userId);
}
