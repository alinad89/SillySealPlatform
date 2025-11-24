package be.kdg.sillysealplatform.chatbot.domain;

import be.kdg.sillysealplatform.chatbot.domain.value.Message;
import be.kdg.sillysealplatform.chatbot.domain.value.id.ChatId;
import be.kdg.sillysealplatform.chatbot.domain.value.User;
import be.kdg.sillysealplatform.chatbot.domain.value.id.UserId;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
public class Chat {
    private ChatId chatId;
    private UserId user;
    private final List<Message> messages;
    private String chatName;

    private Chat(ChatId chatId, UserId user, List<Message> messages, String chatName) {
        this.chatId = chatId;
        this.user = user;
        this.messages = messages;
        this.chatName = chatName;
    }

    private Chat(UserId user, Message message) {
        this(new ChatId(UUID.randomUUID()), user, List.of(message), "");
    }

    public static Chat create(UserId user, String messageContent) {
        return new Chat(user, new Message(false,messageContent));
    }

    public static Chat rehydrate(ChatId chatId, UserId user, List<Message> messages, String chatName) {
        return new Chat(chatId, user, messages, chatName);
    }
}
