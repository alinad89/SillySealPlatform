package be.kdg.sillysealplatform.chatbot.port.in;

import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.port.in.command.CreateChatCommand;

public interface CreateChatUseCase {
    Chat handle(CreateChatCommand command);
}
