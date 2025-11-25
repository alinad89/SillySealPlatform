package be.kdg.sillysealplatform.chatbot.adapter.out;

import be.kdg.sillysealplatform.chatbot.adapter.out.mapper.ChatMapper;
import be.kdg.sillysealplatform.chatbot.adapter.out.repository.ChatRepository;
import be.kdg.sillysealplatform.chatbot.adapter.out.repository.UserRepository;
import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.domain.value.id.ChatId;
import be.kdg.sillysealplatform.chatbot.domain.value.id.UserId;
import be.kdg.sillysealplatform.chatbot.port.out.LoadChatPort;
import be.kdg.sillysealplatform.chatbot.port.out.SaveChatPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ChatJpaAdapter implements SaveChatPort, LoadChatPort {

    private final ChatRepository chatRepository;
    private final UserRepository userRepository;

    @Override
    public Chat save(Chat chat) {
        var userEntity = userRepository.findById(chat.getUser().id()).orElseThrow();
        var chatEntity = chatRepository.save(ChatMapper.toJpa(chat,userEntity));
        return ChatMapper.fromJpa(chatEntity);
    }

    @Override
    public Chat findById(ChatId chatId) {
        return ChatMapper.fromJpa(chatRepository.findById(chatId.id()).orElseThrow());
    }

    @Override
    public List<Chat> findAllByUserId(UserId userId) {
        return chatRepository.findAllByUserUserId(userId.id()).stream()
                .map(ChatMapper::fromJpa)
                .toList();
    }
}
