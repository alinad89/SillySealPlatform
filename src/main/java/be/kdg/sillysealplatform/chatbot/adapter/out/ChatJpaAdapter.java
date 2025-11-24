package be.kdg.sillysealplatform.chatbot.adapter.out;

import be.kdg.sillysealplatform.chatbot.adapter.out.mapper.ChatMapper;
import be.kdg.sillysealplatform.chatbot.adapter.out.repository.ChatRepository;
import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.port.out.SaveChatPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ChatJpaAdapter implements SaveChatPort {

    private final ChatRepository chatRepository;

    @Override
    public Chat save(Chat chat) {
        var chatEntity = chatRepository.save(ChatMapper.toJpa(chat));
        return ChatMapper.fromJpa(chatEntity);
    }
}
