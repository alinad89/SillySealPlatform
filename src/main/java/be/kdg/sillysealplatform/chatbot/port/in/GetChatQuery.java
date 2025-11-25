package be.kdg.sillysealplatform.chatbot.port.in;

import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.port.in.queries.GetChatContentQuery;

public interface GetChatQuery {
    Chat handle(GetChatContentQuery query);
}
