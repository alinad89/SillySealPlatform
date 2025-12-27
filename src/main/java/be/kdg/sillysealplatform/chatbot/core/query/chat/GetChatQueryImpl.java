package be.kdg.sillysealplatform.chatbot.core.query.chat;

import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.port.in.query.GetChatQuery;
import be.kdg.sillysealplatform.chatbot.port.in.dto.querydto.GetChatContentQueryDto;
import be.kdg.sillysealplatform.chatbot.port.out.chat.LoadChatPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetChatQueryImpl implements GetChatQuery {
    private final LoadChatPort loadChatPort;

    @Override
    public Chat handle(GetChatContentQueryDto query) {
        Chat chat = loadChatPort.findById(query.chatId());
        chat.ensureOwnership(query.userId());
        return chat;
    }
}
