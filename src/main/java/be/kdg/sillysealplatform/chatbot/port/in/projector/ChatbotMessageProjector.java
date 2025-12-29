package be.kdg.sillysealplatform.chatbot.port.in.projector;

import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.port.in.dto.command.ProjectChatbotMessageCommand;

public interface ChatbotMessageProjector {
    Chat project(ProjectChatbotMessageCommand command);
}
