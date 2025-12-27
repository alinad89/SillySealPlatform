package be.kdg.sillysealplatform.chatbot.core;

import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.port.in.PostMessageUseCase;
import be.kdg.sillysealplatform.chatbot.port.in.command.PostMessageCommand;
import be.kdg.sillysealplatform.chatbot.port.out.chat.LoadChatPort;
import be.kdg.sillysealplatform.chatbot.port.out.chat.SaveChatPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PostMessageUseCaseImpl implements PostMessageUseCase {
    private final LoadChatPort loadChatPort;
    private final List<SaveChatPort> saveChatPorts;

    @Override
    public Chat handle(PostMessageCommand command) {
        var chat = loadChatPort.findById(command.chatId());
        chat.ensureOwnership(command.user());
        chat.postMessage(command.messageContent());
        saveChatPorts.forEach(p -> p.save(chat));
        return chat;
    }
}
