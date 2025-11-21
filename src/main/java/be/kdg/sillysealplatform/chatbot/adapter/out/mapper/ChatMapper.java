package be.kdg.sillysealplatform.chatbot.adapter.out.mapper;

import be.kdg.sillysealplatform.chatbot.adapter.out.entity.ChatEntity;
import be.kdg.sillysealplatform.chatbot.adapter.out.entity.ChatEntity.MessageEmbeddable;
import be.kdg.sillysealplatform.chatbot.adapter.out.entity.ChatEntity.UserEmbeddable;
import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.domain.value.Message;
import be.kdg.sillysealplatform.chatbot.domain.value.User;
import be.kdg.sillysealplatform.chatbot.domain.value.id.ChatId;
import be.kdg.sillysealplatform.chatbot.domain.value.id.UserId;

import java.util.List;

public class ChatMapper {
    public static Chat fromJpa(ChatEntity entity) {
        List<Message> messages = entity.getMessages().stream()
                .map(m -> new Message(m.isAiMessage(), m.getContent()))
                .toList();

        UserEmbeddable userEmbeddable = entity.getUser();

        User user = new User(
                new UserId(userEmbeddable.getUserId()),
                userEmbeddable.getUsername()
        );

        return Chat.rehydrate(
                new ChatId(entity.getId()),
                user,
                messages,
                entity.getChatName()
        );
    }

    public static ChatEntity toJpa(Chat chat) {
        List<MessageEmbeddable> messageEmbeddables = chat.getMessages().stream()
                .map(m -> new MessageEmbeddable(m.aiMessage(), m.content()))
                .toList();

        UserEmbeddable userEmbeddable = new UserEmbeddable(
                chat.getUser().userId().id(),
                chat.getUser().username()
        );

        return new ChatEntity(
                chat.getChatId().id(),
                userEmbeddable,
                chat.getChatName(),
                messageEmbeddables
        );
    }
}
