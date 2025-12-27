package be.kdg.sillysealplatform.chatbot.port.in.query;

import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.port.in.dto.querydto.GetChatsOfUserQueryDto;

import java.util.List;

public interface GetChatsQuery {
    List<Chat> getAllChats(GetChatsOfUserQueryDto query);
}
