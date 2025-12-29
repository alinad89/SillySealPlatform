package be.kdg.sillysealplatform.chatbot.port.in.usecase;

import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.port.in.dto.command.CreateChatCommand;

public interface CreateChatUseCase {
    Chat handle(CreateChatCommand command);
}
