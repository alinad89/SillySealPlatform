package be.kdg.sillysealplatform.chatbot.port.out;

import be.kdg.sillysealplatform.chatbot.domain.Chat;

public interface SaveChatPort {
    Chat save(Chat chat);
}
