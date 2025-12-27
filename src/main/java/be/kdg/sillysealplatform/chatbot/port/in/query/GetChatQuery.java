package be.kdg.sillysealplatform.chatbot.port.in.query;

import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.port.in.dto.querydto.GetChatContentQueryDto;

public interface GetChatQuery {
    Chat handle(GetChatContentQueryDto query);
}
