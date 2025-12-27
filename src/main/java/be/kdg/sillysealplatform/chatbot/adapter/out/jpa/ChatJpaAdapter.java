package be.kdg.sillysealplatform.chatbot.adapter.out.jpa;

import be.kdg.sillysealplatform.chatbot.adapter.out.jpa.mapper.ChatJpaMapper;
import be.kdg.sillysealplatform.chatbot.adapter.out.repository.ChatRepository;
import be.kdg.sillysealplatform.chatbot.adapter.out.repository.UserRepository;
import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.domain.value.id.ChatId;
import be.kdg.sillysealplatform.chatbot.domain.value.id.UserId;
import be.kdg.sillysealplatform.chatbot.port.out.chat.LoadChatPort;
import be.kdg.sillysealplatform.chatbot.port.out.chat.SaveChatPort;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Order(1)
@Component
@RequiredArgsConstructor
public class ChatJpaAdapter implements SaveChatPort, LoadChatPort {

    private final ChatRepository chatRepository;
    private final UserRepository userRepository;

    @Override
    public Chat save(Chat chat) {
        var userEntity = userRepository.findById(chat.getUser().id())
                .orElseThrow(() -> new IllegalStateException("Chatbot user %s not found; register the user before creating chats".formatted(chat.getUser().id())));
        var chatEntity = chatRepository.save(ChatJpaMapper.toJpa(chat,userEntity));
        return ChatJpaMapper.fromJpa(chatEntity);
    }

    @Override
    public Chat findById(ChatId chatId) {

        return ChatJpaMapper.fromJpa(chatRepository.findById(chatId.id()).orElseThrow());
    }

    @Override
    public List<Chat> findAllByUserId(UserId userId) {
        return chatRepository.findAllByUserUserId(userId.id()).stream()
                .map(ChatJpaMapper::fromJpa)
                .toList();
    }
}
