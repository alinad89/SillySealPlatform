package be.kdg.sillysealplatform.chatbot.core.projector;

import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.port.in.projector.ChatbotMessageProjector;
import be.kdg.sillysealplatform.chatbot.port.in.dto.command.ProjectChatbotMessageCommand;
import be.kdg.sillysealplatform.chatbot.port.out.chat.LoadChatPort;
import be.kdg.sillysealplatform.chatbot.port.out.chat.SaveChatPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ChatbotMessageProjectorImpl implements ChatbotMessageProjector {

    private final LoadChatPort loadChatPort;
    private final List<SaveChatPort> saveChatPorts;

    @Override
    public Chat project(ProjectChatbotMessageCommand command) {
        var chat = loadChatPort.findById(command.chatId());
        chat.updateChatNameIfEmpty(command.chatName());
        chat.postAnswer(command.messageContent());
        saveChatPorts.forEach(p -> p.save(chat));
        return chat;
    }
}
