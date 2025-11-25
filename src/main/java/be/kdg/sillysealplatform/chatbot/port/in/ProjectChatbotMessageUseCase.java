package be.kdg.sillysealplatform.chatbot.port.in;

import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.port.in.command.ProjectChatbotMessageCommand;

public interface ProjectChatbotMessageUseCase {
    Chat project(ProjectChatbotMessageCommand command);
}
