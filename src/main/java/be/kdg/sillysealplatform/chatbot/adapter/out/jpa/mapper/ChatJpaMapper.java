package be.kdg.sillysealplatform.chatbot.adapter.out.jpa.mapper;

import be.kdg.sillysealplatform.chatbot.adapter.out.jpa.entity.ChatJpaEntity;
import be.kdg.sillysealplatform.chatbot.adapter.out.jpa.entity.ChatJpaEntity.MessageEmbeddable;
import be.kdg.sillysealplatform.chatbot.adapter.out.jpa.entity.UserJpaEntity;
import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.domain.value.Message;
import be.kdg.sillysealplatform.chatbot.domain.value.User;
import be.kdg.sillysealplatform.chatbot.domain.value.id.ChatId;
import be.kdg.sillysealplatform.chatbot.domain.value.id.ExternalUserReference;
import be.kdg.sillysealplatform.chatbot.domain.value.id.UserId;

import java.util.List;

public class ChatJpaMapper {
    public static Chat fromJpa(ChatJpaEntity entity) {
        List<Message> messages = entity.getMessages().stream()
                .map(m -> new Message(m.isAiMessage(), m.getContent(), m.getTime()))
                .toList();

        UserJpaEntity userJpaEntity = entity.getUser();

        User user = new User(
                UserId.of(userJpaEntity.getUserId()),
                ExternalUserReference.of(userJpaEntity.getExternalReference()),
                userJpaEntity.getUsername()
        );

        return Chat.rehydrate(
                ChatId.of(entity.getId()),
                UserId.of(user.userId().id()),
                messages,
                entity.getChatName()
        );
    }

    public static ChatJpaEntity toJpa(Chat chat, UserJpaEntity userJpaEntity) {
        List<MessageEmbeddable> messageEmbeddables = chat.getMessages().stream()
                .map(m -> new MessageEmbeddable(m.aiMessage(), m.content(), m.time()))
                .toList();



        return new ChatJpaEntity(
                chat.getChatId().id(),
                userJpaEntity,
                chat.getChatName(),
                messageEmbeddables
        );
    }
}
