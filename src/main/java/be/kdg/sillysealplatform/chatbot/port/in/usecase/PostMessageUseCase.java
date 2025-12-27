package be.kdg.sillysealplatform.chatbot.port.in.usecase;

import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.port.in.dto.command.PostMessageCommand;

public interface PostMessageUseCase {
    Chat handle(PostMessageCommand command);
}
