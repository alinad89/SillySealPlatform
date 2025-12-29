package be.kdg.sillysealplatform.chatbot.core.query.chat;

import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.port.in.query.GetChatsQuery;
import be.kdg.sillysealplatform.chatbot.port.in.dto.querydto.GetChatsOfUserQueryDto;
import be.kdg.sillysealplatform.chatbot.port.out.chat.LoadChatPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetChatsQueryImpl implements GetChatsQuery {
    private final LoadChatPort loadChatPort;

    @Override
    public List<Chat> getAllChats(GetChatsOfUserQueryDto query) {
        return loadChatPort.findAllByUserId(query.id());
    }
}
