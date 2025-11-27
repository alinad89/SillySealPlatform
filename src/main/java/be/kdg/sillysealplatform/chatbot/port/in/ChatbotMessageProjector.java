package be.kdg.sillysealplatform.chatbot.port.in;

import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.port.in.command.ProjectChatbotMessageCommand;

public interface ChatbotMessageProjector {
    Chat project(ProjectChatbotMessageCommand command);
}
