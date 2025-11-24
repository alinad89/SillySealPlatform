package be.kdg.sillysealplatform.chatbot.port.in;

import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.port.in.command.PostMessageCommand;

public interface PostMessageUseCase {
    Chat handle(PostMessageCommand command);
}
