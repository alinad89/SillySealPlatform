package be.kdg.sillysealplatform.chatbot.domain;

import be.kdg.sillysealplatform.chatbot.domain.exception.ChatOwnershipException;
import be.kdg.sillysealplatform.chatbot.domain.value.Message;
import be.kdg.sillysealplatform.chatbot.domain.value.id.ChatId;
import be.kdg.sillysealplatform.chatbot.domain.value.id.UserId;
import be.kdg.sillysealplatform.common.events.DomainEvent;
import be.kdg.sillysealplatform.common.events.chatbot.MessageToChatbotSentEvent;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
public class Chat {
    private ChatId chatId;
    private UserId user;
    private List<Message> messages;
    private String chatName;
    private List<DomainEvent> events = new ArrayList<>();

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
        var chat = new Chat(user, new Message(false,messageContent,LocalDateTime.now()));
        chat.addSentEvent();
        return chat;
    }

    public static Chat rehydrate(ChatId chatId, UserId user, List<Message> messages, String chatName) {
        return new Chat(chatId, user, messages, chatName);
    }

    public void postMessage(String messageContent) {
        var list = new ArrayList<Message>(this.getMessages());
        list.add(new Message(false, messageContent, LocalDateTime.now()));
        this.messages = list;
        this.addSentEvent();
    }

    public void postAnswer(String messageContent) {
        var list = new ArrayList<Message>(this.getMessages());
        list.add(new Message(true, messageContent,LocalDateTime.now()));
        this.messages = list;
    }

    public void updateChatNameIfEmpty(String chatName) {
        if (this.chatName == null || this.chatName.isBlank()) {
            this.chatName = chatName;
        }
    }

    public void ensureOwnership(UserId user) {
        if (!this.user.equals(user)) {
            throw new ChatOwnershipException(this.getChatId().id().toString(), user.toString());
        }
    }

    private void addSentEvent() {
        this.getEvents().add(new MessageToChatbotSentEvent(this.getChatId().id(), this.getUser().id(), this.getChatName(),
                this.getMessages().getLast().content()));
    }
}
