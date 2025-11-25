package be.kdg.sillysealplatform.chatbot.port.in;

import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.port.in.queries.GetChatsOfUserQuery;

import java.util.List;

public interface GetChatsQuery {
    List<Chat> getAllChats(GetChatsOfUserQuery query);
}
